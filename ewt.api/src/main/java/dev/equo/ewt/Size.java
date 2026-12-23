package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
import static dev.equo.ewt.NativeObj.Base.intToBool;
public class Size extends OffsetBase implements SizeI {
  protected Size() {}
  Size(int id) {
    this.id = id;
  }
  public static Size byId(int id) { return new Size(id); }
  static { NativeObj.register("Size", Size::byId); }
  @Builder.Factory
  static Size sizeSize(@Builder.Parameter double width, @Builder.Parameter double height) {
    var id = factories().sizeSize(width,
      height);
    if (id <= 0) throw new RuntimeException("Failed to created widget Size");
    return new Size(id);
  }
  public static SizeSizeBuilder size(double width, double height) {
    return SizeSizeBuilder.sizeSize(width, height);
  }
  @Builder.Factory
  static Size sizeCopy(@Builder.Parameter SizeI source) {
    var id = factories().sizeCopy(source.build());
    if (id <= 0) throw new RuntimeException("Failed to created widget Size");
    return new Size(id);
  }
  public static SizeCopyBuilder copy(SizeI source) {
    return SizeCopyBuilder.sizeCopy(source);
  }
  @Builder.Factory
  static Size sizeSquare(@Builder.Parameter double dimension) {
    var id = factories().sizeSquare(dimension);
    if (id <= 0) throw new RuntimeException("Failed to created widget Size");
    return new Size(id);
  }
  public static SizeSquareBuilder square(double dimension) {
    return SizeSquareBuilder.sizeSquare(dimension);
  }
  @Builder.Factory
  static Size sizeFromWidth(@Builder.Parameter double width) {
    var id = factories().sizeFromWidth(width);
    if (id <= 0) throw new RuntimeException("Failed to created widget Size");
    return new Size(id);
  }
  public static SizeFromWidthBuilder fromWidth(double width) {
    return SizeFromWidthBuilder.sizeFromWidth(width);
  }
  @Builder.Factory
  static Size sizeFromHeight(@Builder.Parameter double height) {
    var id = factories().sizeFromHeight(height);
    if (id <= 0) throw new RuntimeException("Failed to created widget Size");
    return new Size(id);
  }
  public static SizeFromHeightBuilder fromHeight(double height) {
    return SizeFromHeightBuilder.sizeFromHeight(height);
  }
  @Builder.Factory
  static Size sizeFromRadius(@Builder.Parameter double radius) {
    var id = factories().sizeFromRadius(radius);
    if (id <= 0) throw new RuntimeException("Failed to created widget Size");
    return new Size(id);
  }
  public static SizeFromRadiusBuilder fromRadius(double radius) {
    return SizeFromRadiusBuilder.sizeFromRadius(radius);
  }
  public static Size lerp(SizeI a, SizeI b, double t) {
    var id = factories().sizeLerp(a.build(),
      b.build(),
      t);
    if (id == 0) return null;
    if (id < 0) throw new RuntimeException("Failed to created widget Size?");
    return new Size(id);
  }
  public double width() {
    var id = factories().sizeWidth(this);
    return id;
  }
  public double height() {
    var id = factories().sizeHeight(this);
    return id;
  }
  public static Size zero() {
    return Size.size(0.0, 0.0).build();
  }
  public static Size infinite() {
    return Size.size(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY).build();
  }
  @Override
  public Size build() {
    return this;
  }
}
