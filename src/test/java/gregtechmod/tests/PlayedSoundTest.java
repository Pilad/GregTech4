package gregtechmod.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;

import gregtechmod.api.util.GT_PlayedSound;
import java.util.HashMap;
import java.util.Map;
import org.junit.Test;

/**
 * Tests the equals/hashCode contract used by GT_Utility's played-sound deduplication map
 * (sPlayedSoundMap).
 */
public class PlayedSoundTest {

  @Test
  public void equalSounds() {
    GT_PlayedSound a = new GT_PlayedSound("gt.machine.work", 10.7, 64.2, -3.9);
    GT_PlayedSound b = new GT_PlayedSound("gt.machine.work", 10.1, 64.9, -3.2);
    assertEquals(a, b);
    assertEquals(a.hashCode(), b.hashCode());
  }

  @Test
  public void differentCoords() {
    GT_PlayedSound a = new GT_PlayedSound("gt.machine.work", 10, 64, -3);
    GT_PlayedSound b = new GT_PlayedSound("gt.machine.work", 11, 64, -3);
    assertNotEquals(a, b);
  }

  @Test
  public void differentName() {
    GT_PlayedSound a = new GT_PlayedSound("gt.machine.work", 10, 64, -3);
    GT_PlayedSound b = new GT_PlayedSound("gt.machine.hiss", 10, 64, -3);
    assertNotEquals(a, b);
  }

  @Test
  public void nullNameTreatedAsEmpty() {
    GT_PlayedSound a = new GT_PlayedSound(null, 1, 2, 3);
    GT_PlayedSound b = new GT_PlayedSound("", 1, 2, 3);
    assertEquals(a, b);
  }

  @Test
  public void notEqualToOtherTypes() {
    GT_PlayedSound a = new GT_PlayedSound("s", 0, 0, 0);
    assertFalse(a.equals(null));
    assertFalse(a.equals("s"));
  }

  @Test
  public void worksAsMapKey() {
    Map<GT_PlayedSound, Integer> map = new HashMap<>();
    map.put(new GT_PlayedSound("gt.machine.work", 5, 5, 5), 100);
    assertEquals(
        Integer.valueOf(100), map.get(new GT_PlayedSound("gt.machine.work", 5.9, 5.1, 5.5)));
  }
}
