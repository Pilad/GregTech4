package gregtechmod.tests;

import static org.junit.Assert.assertTrue;

import gregtechmod.api.util.WeakList;
import org.junit.Test;

/** @author TheDarkDnKTv */
public class WeakListTest {

  @Test
  public void lifecycle() {
    WeakList<Obj> testList = new WeakList<>();
    assertTrue(testList.toString(), testList.size() == 0);

    testList.add(new Obj("LMAO"));
    testList.add(new Obj("KEK"));
    testList.add(new Obj("KEK1"));
    testList.add(new Obj("KEK2"));
    testList.add(new Obj("KEK3"));
    System.out.println(testList);
    assertTrue(testList.toString(), testList.size() == 5);

    Obj a = testList.get(1);
    assertTrue("KEK".equals(a.value));

    Obj removed = testList.remove(3);
    System.out.println(removed);
    assertTrue(testList.size() == 4);

    System.gc();
    System.err.println(testList);
    assertTrue(!testList.getSecure(0).isPresent());
  }

  private static class Obj {
    final String value;

    Obj(String value) {
      this.value = value;
    }

    @Override
    public String toString() {
      return value;
    }
  }
}
