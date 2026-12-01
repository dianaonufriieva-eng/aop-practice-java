package homework.h13;

import java.util.function.IntPredicate;

// https://leetcode.com/problems/first-bad-version/
public class T1 {

  public int firstBadVersion(int totalVersions, IntPredicate isBadVersion) {
    int left = 1;
    int right = totalVersions;

    while (left < right) {
      int mid = left + (right - left) / 2;
      if (isBadVersion.test(mid)) {
        right = mid;
      } else {
        left = mid + 1;
      }
    }

    return left;
  }
}
