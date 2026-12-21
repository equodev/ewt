part of '../../gen.dart';

class EnumGen implements AGen {
  Types generation;
  EnumElement enumType;
  StringBuffer javaFile = StringBuffer();

  EnumGen(this.generation, this.enumType);

  @override
  String objType() => 'int';

  @override
  String dartToC(String theVar) => '$theVar.index';

  @override
  void gen() {
    genJavaClass();
  }

  /// The constants Java sees. A private one (`ContentSensitivity._unknown`)
  /// is Flutter's own sentinel: no caller may pass it, so Java must not
  /// offer it.
  ///
  /// Values cross the bridge as their index, so only trailing private
  /// constants can go: dropping one from the middle would shift every
  /// constant after it. That case keeps them all and warns.
  List<String> _publicConstants() {
    final names = enumType.fields
        .where((f) => f.isEnumConstant)
        .map((f) => f.name!)
        .toList();
    final public = names.takeWhile((n) => !n.startsWith('_')).toList();
    if (names.skip(public.length).any((n) => !n.startsWith('_'))) {
      warn('enum ${enumType.name}: a private constant precedes a public one; '
          'all constants are kept so indexes stay aligned');
      return names;
    }
    return public;
  }

  String genJavaClass() {
    javaFile
      ..writeln('package dev.equo.ewt;')
      ..writeln('public enum ${enumType.name} {');
    javaFile.writeln(_publicConstants().map(_escape4D).join(', '));
    javaFile.writeln('}');
    return javaFile.toString();
  }

  void write() {
    _writeJ(enumType.name!, javaFile.toString());
  }
}
