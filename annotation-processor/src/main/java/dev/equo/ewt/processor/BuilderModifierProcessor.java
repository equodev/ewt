package dev.equo.ewt.processor;

import com.google.auto.service.AutoService;

import javax.annotation.processing.*;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.TypeMirror;
import javax.tools.JavaFileObject;
import java.io.IOException;
import java.io.Writer;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@AutoService(Processor.class)
@SupportedAnnotationTypes({/*"org.immutables.builder.Builder.Factory",*/ "org.immutables.value.Generated"})
@SupportedSourceVersion(SourceVersion.RELEASE_17)
public class BuilderModifierProcessor extends AbstractProcessor {

  private TypeElement widgetEl;
  private TypeElement genAnno;

  @Override
  public synchronized void init(ProcessingEnvironment processingEnv) {
    super.init(processingEnv);
    widgetEl = processingEnv.getElementUtils().getTypeElement("dev.equo.ewt.Widget");
    genAnno = processingEnv.getElementUtils().getTypeElement("org.immutables.value.Generated");
  }

  @Override
  public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
    for (Element el : roundEnv.getElementsAnnotatedWith(genAnno)) {
      TypeElement builderTypeEl = (TypeElement) el;
      if (builderTypeEl.getInterfaces().isEmpty()) {
        TypeMirror widgetClass = builderTypeEl.getEnclosedElements().stream()
            .filter(m -> "build".equals(m.getSimpleName().toString()))
            .map(ExecutableElement.class::cast)
            .map(ExecutableElement::getReturnType).findFirst().get();
        String widgetIName = widgetClass + "I";
        boolean isWidget = processingEnv.getTypeUtils().isSubtype(widgetClass, widgetEl.asType());
        String extend = isWidget ? "extends Widget" : "";
        try {
          JavaFileObject fileObj = processingEnv.getElementUtils().getFileObjectOf(builderTypeEl);
          String content = fileObj.getCharContent(true).toString();
          String modifiedSource = content.replace("Builder {", "Builder "+extend+" implements " + widgetIName + " {");
          modifiedSource = addBoxedSetters(valueSettersTakeNull(hideOptionalSetters(modifiedSource)));
          for (String param : markedParams(builderTypeEl, DEFAULT_WHEN_UNSET)) {
            String rewritten = startUnsetAsNull(modifiedSource, param);
            if (rewritten.equals(modifiedSource)) {
              // Left as it is, the field would start as an empty Optional and every unset param
              // would reach Flutter as an explicit null: the bug the mark exists to prevent.
              processingEnv.getMessager().printError(
                  "@DefaultWhenUnset " + param + ": no Optional field to start at null in " + el.getSimpleName(), el);
            }
            modifiedSource = rewritten;
          }
          processingEnv.getMessager().printNote("Modifying " + el.getSimpleName());
          try (Writer writer = fileObj.openWriter()) {
            writer.write(modifiedSource);
          }
        } catch (IOException e) {
          throw new RuntimeException(e);
        }
      }
    }

    return annotations.stream().anyMatch(a -> a.getQualifiedName().toString().equals("org.immutables.value.Generated"));
  }

  private static final String DEFAULT_WHEN_UNSET = "dev.equo.ewt.util.DefaultWhenUnset";

  /**
   * Names of the factory params that carry {@code annotation}. The builder's
   * {@code @Generated(from = "Transform.transformRotate")} names the factory it was made from.
   */
  private List<String> markedParams(TypeElement builder, String annotation) {
    String from = builder.getAnnotationMirrors().stream()
        .filter(a -> a.getAnnotationType().asElement().equals(genAnno))
        .flatMap(a -> a.getElementValues().entrySet().stream())
        .filter(e -> e.getKey().getSimpleName().contentEquals("from"))
        .map(e -> String.valueOf(e.getValue().getValue()))
        .findFirst().orElse("");
    int dot = from.lastIndexOf('.');
    String pkg = processingEnv.getElementUtils().getPackageOf(builder).getQualifiedName().toString();
    TypeElement owner = dot < 0 ? null
        : processingEnv.getElementUtils().getTypeElement(pkg + "." + from.substring(0, dot));
    String factory = from.substring(dot + 1);
    List<ExecutableElement> factories = owner == null ? List.of()
        : owner.getEnclosedElements().stream()
            .filter(m -> m instanceof ExecutableElement && m.getSimpleName().contentEquals(factory))
            .map(ExecutableElement.class::cast)
            .toList();
    if (factories.isEmpty()) {
      // Without the factory its marks cannot be read, and a marked field left as an empty
      // Optional sends every unset param to Flutter as null. Do not build that quietly.
      processingEnv.getMessager().printError(
          "Cannot find the factory '" + from + "' of " + builder.getSimpleName() + " to read its parameter marks", builder);
      return List.of();
    }
    return factories.stream()
        .flatMap(m -> m.getParameters().stream())
        .filter(p -> p.getAnnotationMirrors().stream()
            .anyMatch(a -> a.getAnnotationType().toString().equals(annotation)))
        .map(p -> p.getSimpleName().toString())
        .toList();
  }

  /**
   * A builder is written the way the Flutter constructor is called: a value, or {@code null}.
   * Immutables also gives every optional attribute a setter that takes an Optional; with both
   * public, {@code .origin(null)} does not compile (the call is ambiguous) and callers are
   * offered a wrapper they never need. Those setters become private.
   */
  static String hideOptionalSetters(String builderSource) {
    return builderSource.replaceAll(
        "(?m)^  public final (\\S+ \\w+\\(Optional(?:Int|Double|Long)?[< ])", "  private final $1");
  }

  /** The value setter of an object attribute takes {@code null} instead of throwing on it. */
  static String valueSettersTakeNull(String builderSource) {
    return builderSource.replaceAll("= Optional\\.of\\((\\w+)\\);", "= Optional.ofNullable($1);");
  }

  private static final java.util.regex.Pattern PRIMITIVE_SETTER = java.util.regex.Pattern.compile(
      "(?m)^  public final (\\S+) (\\w+)\\((int|double|long|boolean) \\2\\) \\{\\n"
          + "(?:    .*\\n)*?    this\\.\\2 = (Optional\\w*)\\.of(?:Nullable)?\\(\\2\\);\\n"
          + "(?:    .*\\n)*?  \\}\\n");

  /**
   * Next to the setter of an optional number or boolean, {@code width(double)}, adds
   * {@code width(Double)}, which takes {@code null}. Both are needed: only the boxed one can be
   * given {@code null}, and only the primitive one lets {@code .width(100)} keep compiling (an
   * int literal widens to double, it does not box to Double).
   */
  static String addBoxedSetters(String builderSource) {
    java.util.Map<String, String> boxed =
        java.util.Map.of("int", "Integer", "double", "Double", "long", "Long", "boolean", "Boolean");
    return PRIMITIVE_SETTER.matcher(builderSource).replaceAll(m -> {
      String builder = m.group(1), name = m.group(2), optional = m.group(4);
      return java.util.regex.Matcher.quoteReplacement(m.group()
          + "\n  /** As {@link #" + name + "(" + m.group(3) + ")}, and {@code null} where the Flutter argument may be null. */\n"
          + "  public final " + builder + " " + name + "(" + boxed.get(m.group(3)) + " " + name + ") {\n"
          + "    return " + name + "(" + name + " == null ? " + optional + ".empty() : " + optional + ".of(" + name + "));\n"
          + "  }\n");
    });
  }

  /**
   * Starts the builder field of {@code param} at {@code null} instead of an empty Optional, so
   * "never set" reaches the factory as {@code null} and a setter given {@code null} leaves an
   * empty Optional. Setters only assign the field, and {@code build()} only passes it on.
   */
  static String startUnsetAsNull(String builderSource, String param) {
    return builderSource.replaceAll(
        "(private Optional(?:Int|Double|Long|<[^;=]*>) " + java.util.regex.Pattern.quote(param) + ") = Optional\\w*\\.empty\\(\\);",
        "$1 = null;");
  }

}