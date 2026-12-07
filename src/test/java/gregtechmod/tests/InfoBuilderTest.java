package gregtechmod.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import gregtechmod.api.util.InfoBuilder;
import java.util.List;
import java.util.Map;
import org.junit.Test;

public class InfoBuilderTest {

  @Test
  public void buildsKeyValueMap() {
    Map<String, List<Object>> info =
        InfoBuilder.create().newKey("Voltage", 32, 64).newKey("Tier", "LV").build();

    assertEquals(2, info.size());
    assertEquals(2, info.get("Voltage").size());
    assertEquals("LV", info.get("Tier").get(0));
  }

  @Test
  public void setKeyAppendsToExisting() {
    Map<String, List<Object>> info =
        InfoBuilder.create().newKey("Tier", "LV").setKey("Tier").addValue("MV").build();

    assertEquals(2, info.get("Tier").size());
    assertEquals("MV", info.get("Tier").get(1));
  }

  @Test
  public void addValueWithoutKeyThrows() {
    try {
      InfoBuilder.create().addValue("x");
      fail("Expected IllegalStateException");
    } catch (IllegalStateException expected) {
    }
  }

  @Test
  public void invalidKeyThrows() {
    try {
      InfoBuilder.create().newKey("");
      fail("Expected IllegalArgumentException");
    } catch (IllegalArgumentException expected) {
    }
  }

  @Test
  public void builtMapIsUnmodifiable() {
    Map<String, List<Object>> info = InfoBuilder.create().newKey("A", 1).build();
    try {
      info.put("B", null);
      fail("Expected UnsupportedOperationException");
    } catch (UnsupportedOperationException expected) {
    }
    assertTrue(info.containsKey("A"));
  }
}
