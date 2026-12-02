// Synthetic shapes for gap_report_test.dart that Flutter offers only mixed
// with other gaps: a callback whose sole problem is its arity, and an
// abstract type with a subclass that needs the abstract type itself.

typedef SixInts = void Function(int a, int b, int c, int d, int e, int f);

class SixArgHolder {
  final SixInts callback;
  const SixArgHolder(this.callback);
}

abstract class Shape {
  const Shape();
}

class Wrapped extends Shape {
  final Shape inner;
  const Wrapped(this.inner);
}

class Plain extends Shape {
  const Plain();
}

class Holder {
  final Shape shape;
  const Holder(this.shape);
}

class NeedsWrapped {
  final Wrapped wrapped;
  const NeedsWrapped(this.wrapped);
}
