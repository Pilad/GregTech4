package gregtechmod.api.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

/** Collection helpers. */
public class GT_CollectionUtil {

  @SafeVarargs
  public static <E> E selectItemInList(int aIndex, E aReplacement, E... aList) {
    if (aList == null || aList.length == 0) return aReplacement;
    if (aList.length <= aIndex) return aList[aList.length - 1];
    if (aIndex < 0) return aList[0];
    return aList[aIndex];
  }

  public static <E> E selectItemInList(int aIndex, E aReplacement, List<E> aList) {
    if (aList == null || aList.isEmpty()) return aReplacement;
    if (aList.size() <= aIndex) return aList.get(aList.size() - 1);
    if (aIndex < 0) return aList.get(0);
    return aList.get(aIndex);
  }

  /** Why the fuck do neither Java nor Guava have a Function to do this? */
  public static <K, V extends Comparable<V>> LinkedHashMap<K, V> sortMapByValuesAcending(
      Map<K, V> aMap) {
    List<Map.Entry<K, V>> tEntrySet = new LinkedList<Map.Entry<K, V>>(aMap.entrySet());
    Collections.sort(
        tEntrySet,
        new Comparator<Map.Entry<K, V>>() {
          @Override
          public int compare(Entry<K, V> aValue1, Entry<K, V> aValue2) {
            return aValue1.getValue().compareTo(aValue2.getValue());
          }
        });
    LinkedHashMap<K, V> rMap = new LinkedHashMap<K, V>();
    for (Map.Entry<K, V> tEntry : tEntrySet) rMap.put(tEntry.getKey(), tEntry.getValue());
    return rMap;
  }

  /** Why the fuck do neither Java nor Guava have a Function to do this? */
  public static <K, V extends Comparable<V>> LinkedHashMap<K, V> sortMapByValuesDescending(
      Map<K, V> aMap) {
    List<Map.Entry<K, V>> tEntrySet = new LinkedList<Map.Entry<K, V>>(aMap.entrySet());
    Collections.sort(
        tEntrySet,
        new Comparator<Map.Entry<K, V>>() {
          @Override
          public int compare(Entry<K, V> aValue1, Entry<K, V> aValue2) {
            return -aValue1.getValue().compareTo(aValue2.getValue());
          }
        });
    LinkedHashMap<K, V> rMap = new LinkedHashMap<K, V>();
    for (Map.Entry<K, V> tEntry : tEntrySet) rMap.put(tEntry.getKey(), tEntry.getValue());
    return rMap;
  }
}
