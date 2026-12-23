package dev.equo.ewt;

import dev.equo.ewt.web.EwtDiff;
import dev.equo.ewt.web.Patch;
import dev.equo.ewt.web.EwtNode;
import dev.equo.ewt.web.EwtPatchJson;
import dev.equo.ewt.web.EwtNodeJson;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static dev.equo.ewt.EWT.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The web transport carries the three states of a param with a Flutter default in the node's
 * params: no key (unset, the decoder applies the default), the key with JSON null (a {@code null}
 * passed to the setter) and the key with the value.
 */
class DefaultWhenUnsetCaptureTest {

  private static EwtNode textField(java.util.concurrent.Callable<Widget> build) throws Exception {
    return EwtWebCapture.captureSubtree(build).root;
  }

  @Test
  void unsetWritesNoKey() throws Exception {
    EwtNode node = textField(() -> TextField().build());
    assertFalse(node.params().containsKey("maxLines"));
    assertFalse(EwtNodeJson.encode(node).contains("\"maxLines\""));
  }

  @Test
  void nullWritesTheKeyWithNull() throws Exception {
    EwtNode node = textField(() -> TextField().maxLines(null).build());
    assertSame(EwtNodeJson.EXPLICIT_NULL, node.params().get("maxLines"));
    assertTrue(EwtNodeJson.encode(node).contains("\"maxLines\":null"));
  }

  @Test
  void aValueWritesTheValue() throws Exception {
    Map<String, Object> params = textField(() -> TextField().maxLines(3).build()).params();
    assertEquals(3, params.get("maxLines"));
  }

  /**
   * A rebuild that changes the param between a value and an explicit null keeps the tree's shape,
   * so it travels as a patch op: the op has to carry the null, in both directions.
   */
  @Test
  void aChangeToAndFromAnExplicitNullTravelsAsAPatch() throws Exception {
    EwtNode three = textField(() -> TextField().maxLines(3).build());
    EwtNode noLimit = textField(() -> TextField().maxLines(null).build());

    Patch toNull = EwtDiff.diff(three, noLimit);
    assertFalse(toNull.structural());
    assertTrue(EwtPatchJson.encodePatch(toNull).contains("\"maxLines\":null"));

    Patch toValue = EwtDiff.diff(noLimit, three);
    assertFalse(toValue.structural());
    assertTrue(EwtPatchJson.encodePatch(toValue).contains("\"maxLines\":3"));
  }

  /** A plain null param is still skipped: only the marker is an explicit null. */
  @Test
  void anUnmarkedOptionalLeftUnsetWritesNoKey() throws Exception {
    EwtNode node = textField(() -> TextField().build());
    assertFalse(EwtNodeJson.encode(node).contains("\"minLines\""));
  }
}
