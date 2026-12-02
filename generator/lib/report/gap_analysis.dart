import 'dart:collection';

import 'package:analyzer/dart/element/element.dart';
import 'package:analyzer/dart/element/type.dart';

import '../types.dart';

/// What a missing type needs, and what that costs. The cost unit is "one line
/// in `generation_index.dart`"; a null cost means no fix exists yet and the
/// widgets that need the type are deferred.
enum GapCategory {
  missingClass('missing-class', 1, 'add the class to the index'),
  missingAbstract('missing-abstract', 1, 'add a concrete subclass to the index'),
  missingWidget('missing-widget', 1, 'add the widget to the index'),
  abstractFactoryHost('abstract-with-factory-ctors', 3, 'route it to AbstractFactoryHostGen (modify-generator)'),
  containerShape('container-shape', 5, 'new or extended TypeHandler (modify-generator)'),
  functionShape('function-shape', 8, 'extend FunctionHandler (modify-generator)'),
  controllerOrState('controller-or-state', 8, 'new shape in its own MR (modify-generator)'),
  userSubclass('user-subclass', 8, 'new shape for user-implemented subclasses (modify-generator)'),
  noPublicCtor('no-public-ctor', null, 'defer: Flutter exposes no public constructor'),
  platform('platform', null, 'defer: dart: library type'),
  private('private', null, 'defer: private Flutter type');

  final String id;
  final int? cost;
  final String fix;
  const GapCategory(this.id, this.cost, this.fix);

  /// Fixed by adding lines to the index, as opposed to changing the generator.
  bool get isIndexAdd => this == missingClass || this == missingAbstract || this == missingWidget;
}

/// One thing a widget is missing: a class, a container or function shape, or
/// an arity. Identity is [key], so the same missing class found through two
/// paths counts once.
class Leaf {
  final String key;
  final GapCategory category;
  final String label;
  final ClassElement? element;

  /// For a subclass chosen to satisfy an abstract type (or widget subtype),
  /// the type it satisfies.
  final ClassElement? satisfiesElement;

  Leaf(this.key, this.category, this.label, {this.element, this.satisfiesElement});

  String? get satisfies => satisfiesElement?.name;

  /// The gap this leaf closes: the abstract type for a chosen subclass,
  /// otherwise the leaf itself.
  String get gapKey => satisfies ?? key;

  @override
  bool operator ==(Object other) => other is Leaf && other.key == key;
  @override
  int get hashCode => key.hashCode;
}

/// The cheapest known way to make one class constructible from Java.
class Plan {
  /// Everything that has to be added, transitively, deduplicated.
  final List<Leaf> items;

  /// Sum of the items' costs; null when any item has no fix.
  final int? cost;

  /// 0 when nothing is missing; otherwise one more than the deepest
  /// dependency it waits on.
  final int level;

  /// The constructor or static factory the plan builds through.
  final FunctionTypedElement? via;

  /// Optional params of [via] whose type stays unsupported: the widget comes
  /// out partial until they are covered too.
  final List<String> optionalMissing;

  const Plan(this.items, this.cost, this.level, this.via, this.optionalMissing);

  static const none = Plan([], 0, 0, null, []);
  bool get isDeferred => cost == null;
}

/// Answers "what does it take to support this type?" without disturbing the
/// generation that already ran.
///
/// Every question goes through [Types.supportedType] — the predicate the
/// emitters use — inside [isolated], which swaps out the sets that call
/// records into, so the analysis neither adds `warn:` lines nor changes what
/// the next emission would see.
class GapAnalysis {
  final Types types;
  final Set<ClassElement> index;

  /// Public classes visible through the Flutter libraries the index imports.
  final List<ClassElement> universe;

  GapAnalysis(this.types, this.index, this.universe);

  late final List<ClassElement> _concrete = universe.where((c) => !c.isAbstract && !c.isPrivate).toList();

  /// Display strings of every unsupported type visited while decomposing,
  /// used to tell which `warn: unsupported type` lines a real param explains.
  final Set<String> visited = {};

  // ---------------------------------------------------------------- sandbox

  T isolated<T>(T Function() body, {Iterable<ClassElement> extra = const []}) {
    final unsupported = types.unsupportedTypes;
    final required = types.requiredTypes;
    final widgets = types.widgets;
    types.unsupportedTypes = {};
    types.requiredTypes = {};
    if (extra.isNotEmpty) types.widgets = [...widgets, ...extra];
    try {
      return body();
    } finally {
      types.unsupportedTypes = unsupported;
      types.requiredTypes = required;
      types.widgets = widgets;
    }
  }

  final Map<DartType, bool> _supported = {};
  bool supported(DartType t) => _supported.putIfAbsent(t, () => isolated(() => types.supportedType(t)));
  bool supportedWith(DartType t, Iterable<ClassElement> extra) => isolated(() => types.supportedType(t), extra: extra);

  // ------------------------------------------------------------- decompose

  /// Every reason [t] is unsupported, with no short-circuit: a callback type
  /// reports all of its unsupported params and its return type, plus its
  /// arity when the Java side has no interface for it.
  Set<Leaf> leavesOf(DartType t) => _leaves(t, {});

  Set<Leaf> _leaves(DartType t, Set<DartType> visiting) {
    if (supported(t)) return const {};
    if (!visiting.add(t)) return const {};
    visited.add(t.getDisplayString());
    try {
      if (t is FunctionType) return _functionLeaves(t, visiting);
      if (t is TypeParameterType) return _leaves(t.bound, visiting);
      if (t is InterfaceType) return _interfaceLeaves(t, visiting);
      return {Leaf('other:${t.getDisplayString()}', GapCategory.platform, t.getDisplayString())};
    } finally {
      visiting.remove(t);
    }
  }

  Set<Leaf> _functionLeaves(FunctionType t, Set<DartType> visiting) {
    final out = <Leaf>{};
    final arity = t.formalParameters.length;
    if (arity > FunctionHandler.maxArity) {
      out.add(Leaf('fn-arity:$arity', GapCategory.functionShape, 'callback with $arity args (Java stops at ${FunctionHandler.maxArity})'));
    }
    for (final p in t.formalParameters) {
      if (p.type is TypeParameterType) continue;
      out.addAll(_leaves(p.type, visiting));
    }
    if (t.returnType is! VoidType) out.addAll(_leaves(t.returnType, visiting));
    if (out.isEmpty) {
      final shown = t.getDisplayString();
      out.add(Leaf('fn-shape:$shown', GapCategory.functionShape, shown));
    }
    return out;
  }

  static const _handledContainers = {'Iterable', 'Future', 'FutureOr', 'WidgetStateProperty'};

  Set<Leaf> _interfaceLeaves(InterfaceType t, Set<DartType> visiting) {
    final args = t.typeArguments;
    if (t.isDartCoreList && args.length == 1) {
      final a = args.first;
      if (a.isDartCoreDouble || a.isDartCoreInt) {
        return {Leaf('container:List<${a.getDisplayString()}>', GapCategory.containerShape, 'List<${a.getDisplayString()}>')};
      }
      return _leaves(a, visiting);
    }
    if (t.isDartCoreMap && args.length == 2) {
      final out = <Leaf>{};
      if (!args.first.isDartCoreInt) {
        final k = args.first.getDisplayString();
        out.add(Leaf('container:Map<$k, …>', GapCategory.containerShape, 'Map<$k, …>'));
      }
      out.addAll(_leaves(args[1], visiting));
      return out;
    }
    if (t.isDartCoreSet) {
      return {Leaf('container:Set', GapCategory.containerShape, 'Set<…>'), for (final a in args) ..._leaves(a, visiting)};
    }
    if (_handledContainers.contains(t.element.name)) {
      return {for (final a in args) ..._leaves(a, visiting)};
    }
    return {classLeaf(t.element)};
  }

  /// The missing class, classified by what it would take to support it.
  Leaf classLeaf(InterfaceElement e) {
    final name = e.name ?? '?';
    final lib = e.library.uri.toString();
    if (name.startsWith('_')) return Leaf(name, GapCategory.private, name, element: e is ClassElement ? e : null);
    if (lib.startsWith('dart:') && lib != 'dart:ui') return Leaf(name, GapCategory.platform, '$name ($lib)');
    if (e is! ClassElement) return Leaf(name, GapCategory.noPublicCtor, name);
    if (_isControllerOrState(e)) return Leaf(name, GapCategory.controllerOrState, name, element: e);
    if (e.isAbstract) {
      final via = resolveAbstract(e);
      return Leaf(name, via.category, via.subclass == null ? name : '$name (via ${via.subclass!.name})', element: e);
    }
    if (_candidates(e).isEmpty) return Leaf(name, GapCategory.noPublicCtor, name, element: e);
    return Leaf(name, GapCategory.missingClass, name, element: e);
  }

  static const _stateful = {'ChangeNotifier', 'State', 'GlobalKey', 'ScrollPosition'};

  /// Objects with identity and a lifecycle: Java can't describe them as a
  /// value, it has to hold and drive one. `*Controller` catches the ones that
  /// don't extend ChangeNotifier (MenuController).
  bool _isControllerOrState(ClassElement e) =>
      _stateful.contains(e.name) || e.name!.endsWith('Controller') ||
      e.allSupertypes.any((s) => _stateful.contains(s.element.name));

  // ------------------------------------------------------------------ plans

  /// Ways to build the class from Java, mirroring `WidgetGen.gen`: public
  /// constructors plus public static methods that return the class; for
  /// abstract classes, only factory constructors. Static lookups that take a
  /// `BuildContext` (`Router.of`) find an existing instance rather than build
  /// one, so they don't count.
  List<FunctionTypedElement> _candidates(ClassElement c) => [
        ...c.constructors.where((k) => k.isPublic && (!c.isAbstract || k.isFactory)),
        if (!c.isAbstract)
          ...c.methods.where((m) =>
              m.isStatic && m.isPublic && m.returnType.element == c &&
              !m.formalParameters.any((p) => p.type.element?.name == 'BuildContext')),
      ];

  final Map<ClassElement, Plan> _plans = {};

  // Plans and abstract resolutions recurse into each other and can loop back
  // (`Wrapped(Shape inner)` is a `Shape`). An answer reached through a loop
  // depends on where the loop was entered, so it is only memoized once the
  // computation it looped back to has finished — the lowlink rule of Tarjan's
  // SCC algorithm. Anything memoized is then the same whatever order the
  // report asks in.
  final List<Object> _stack = [];
  static const _noLoop = 1 << 30;
  int _low = _noLoop;

  T _guarded<T extends Object>(Object key, T? Function() cached, void Function(T) store, T Function() compute,
      T Function() onLoop) {
    final hit = cached();
    if (hit != null) return hit;
    final at = _stack.indexOf(key);
    if (at >= 0) {
      if (at < _low) _low = at;
      return onLoop();
    }
    final depth = _stack.length;
    final outer = _low;
    _low = _noLoop;
    _stack.add(key);
    try {
      final result = compute();
      if (_low >= depth) store(result);
      return result;
    } finally {
      _stack.removeLast();
      final mine = _low >= depth ? _noLoop : _low;
      _low = outer < mine ? outer : mine;
    }
  }

  bool _inProgress(ClassElement c) => _stack.contains(c);

  /// The cheapest way to make [c] constructible: for each candidate
  /// constructor, everything its required params (and return type) are
  /// missing, expanded transitively; the cheapest candidate wins.
  ///
  /// A class whose constructor needs itself, directly or through others, adds
  /// nothing new when the loop closes: it is already in the plan that reached
  /// it.
  Plan planFor(ClassElement c) => _guarded(c, () => _plans[c], (p) => _plans[c] = p, () {
        Plan? best;
        for (final f in _candidates(c)) {
          final plan = _planThrough(c, f);
          if (best == null || _better(plan, best)) best = plan;
        }
        return best ?? Plan([Leaf(c.name!, GapCategory.noPublicCtor, c.name!, element: c)], null, 1, null, const []);
      }, () => Plan.none);

  static bool _better(Plan a, Plan b) {
    if (a.cost != null && b.cost == null) return true;
    if (a.cost == null) return false;
    if (a.cost != b.cost) return a.cost! < b.cost!;
    if (a.level != b.level) return a.level < b.level;
    return a.optionalMissing.length < b.optionalMissing.length;
  }

  Plan _planThrough(ClassElement c, FunctionTypedElement f) {
    final items = LinkedHashSet<Leaf>();
    var level = 0;
    void need(Leaf leaf) {
      if (leaf.element == c) return;
      final (sub, subLevel) = _expand(leaf);
      items.addAll(sub);
      if (subLevel > level) level = subLevel;
    }

    for (final p in f.formalParameters.where((p) => p.isRequired)) {
      leavesOf(p.type).forEach(need);
      for (final w in _specificWidgets(p.type)) {
        if (w != c && !usableWidget(w)) need(_widgetLeaf(w));
      }
    }
    leavesOf(f.returnType).forEach(need);
    // `key` is missing from every widget while Key is unsupported; it is
    // reported once, as the Key gap, instead of on every widget.
    final optionalMissing = [
      for (final p in f.formalParameters.where((p) => !p.isRequired))
        if (p.type.element?.name != 'Key' && !supported(p.type)) p.name ?? '?',
    ];
    return Plan(items.toList(), _cost(items), level, f, optionalMissing);
  }

  static int? _cost(Iterable<Leaf> items) {
    var total = 0;
    for (final i in items) {
      final c = i.category.cost;
      if (c == null) return null;
      total += c;
    }
    return total;
  }

  /// The leaf plus whatever adding it drags in, and how deep that goes.
  (List<Leaf>, int) _expand(Leaf leaf) {
    final e = leaf.element;
    switch (leaf.category) {
      case GapCategory.missingClass:
        final sub = planFor(e!);
        return ([leaf, ...sub.items], sub.level + 1);
      case GapCategory.missingAbstract:
      case GapCategory.missingWidget:
        final target = leaf.category == GapCategory.missingWidget ? _widgetTarget(e!) : resolveAbstract(e!).subclass;
        if (target == null) return ([leaf], 1);
        final sub = planFor(target);
        final chosen = Leaf(target.name!, leaf.category, target.name!, element: target, satisfiesElement: target == e ? null : e);
        return ([chosen, ...sub.items], sub.level + 1);
      default:
        return ([leaf], 1);
    }
  }

  final Map<ClassElement, ({GapCategory category, ClassElement? subclass})> _abstracts = {};

  /// How an abstract type gets supported: through its cheapest concrete
  /// public subclass (the abstract then passes `supportedType` via
  /// `isSubtype`), through its own factory constructors, or only through a
  /// user-written subclass (CustomPainter-like).
  ///
  /// A subclass still being planned is skipped: it is planned because
  /// something on the way needs it, so it would need [a] itself, and picking
  /// it would satisfy [a] with a class that can't be built yet.
  ({GapCategory category, ClassElement? subclass}) resolveAbstract(ClassElement a) =>
      _guarded(('abstract', a), () => _abstracts[a], (r) => _abstracts[a] = r, () => _resolveAbstract(a),
          () => (category: GapCategory.missingAbstract, subclass: null));

  ({GapCategory category, ClassElement? subclass}) _resolveAbstract(ClassElement a) {
    ClassElement? best;
    Plan? bestPlan;
    var onlyStateful = false;
    for (final s in _concrete.where((s) => s.allSupertypes.any((t) => t.element == a))) {
      if (_isControllerOrState(s)) {
        onlyStateful = true;
        continue;
      }
      if (_inProgress(s)) continue;
      final plan = planFor(s);
      if (plan.isDeferred) continue;
      if (bestPlan == null || _better(plan, bestPlan)) {
        best = s;
        bestPlan = plan;
      }
    }
    final GapCategory category;
    if (best != null) {
      category = GapCategory.missingAbstract;
    } else if (a.constructors.any((k) => k.isPublic && k.isFactory)) {
      category = GapCategory.abstractFactoryHost;
    } else if (onlyStateful) {
      category = GapCategory.controllerOrState;
    } else {
      category = GapCategory.userSubclass;
    }
    return (category: category, subclass: best);
  }

  // --------------------------------------------------------------- widgets

  bool isWidget(Element? e) => types.isWidget(e);

  /// A widget type is usable from Java when it is `Widget` itself, or the
  /// index holds it or one of its subtypes. The generator accepts any widget
  /// type in a param, so an unusable one never shows up as unsupported: the
  /// param exists but nothing in Java can fill it.
  bool usableWidget(ClassElement w) =>
      w == types.widgetElement || index.contains(w) || index.any((i) => types.isSubtype(i, w));

  /// Specific widget types a param needs (`DropdownMenuItem`, not `Widget`),
  /// looking through lists.
  Iterable<ClassElement> _specificWidgets(DartType t) sync* {
    if (t is InterfaceType) {
      if ((t.isDartCoreList || t.element.name == 'Iterable') && t.typeArguments.length == 1) {
        yield* _specificWidgets(t.typeArguments.first);
      } else if (t.element is ClassElement && isWidget(t.element) && t.element != types.widgetElement) {
        yield t.element as ClassElement;
      }
    }
  }

  Leaf _widgetLeaf(ClassElement w) => Leaf(w.name!, GapCategory.missingWidget, w.name!, element: w);

  /// The widget to add for a param typed [w]: [w] itself when concrete,
  /// otherwise its cheapest concrete subclass.
  ClassElement? _widgetTarget(ClassElement w) {
    if (!w.isAbstract) return w;
    return resolveAbstract(w).subclass;
  }
}
