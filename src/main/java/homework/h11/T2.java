package homework.h11;

// https://leetcode.com/problems/majority-element/
public class T2 {
  public int majorityElement(int[] nums) {
    if (nums.length == 0) {
      throw new IllegalArgumentException("Array must not be empty");
    }
    int candidate = 0;
    int count = 0;
    for (int num : nums) {
      if (count == 0) {
        candidate = num;
      }
      count += (num == candidate) ? 1 : -1;
    }
    return candidate;
  }
}
