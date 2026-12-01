package homework.h12;

// https://leetcode.com/problems/relative-sort-array/
public class T2 {
  private static final int MAX_VALUE = 1000;

  public int[] relativeSortArray(int[] arr1, int[] arr2) {
    int[] counts = new int[MAX_VALUE + 1];
    for (int value : arr1) {
      counts[value]++;
    }

    int[] result = new int[arr1.length];
    int writeIndex = 0;

    for (int target : arr2) {
      while (counts[target] > 0) {
        result[writeIndex++] = target;
        counts[target]--;
      }
    }

    for (int i = 0; i < counts.length; i++) {
      while (counts[i] > 0) {
        result[writeIndex++] = i;
        counts[i]--;
      }
    }

    return result;
  }
}
