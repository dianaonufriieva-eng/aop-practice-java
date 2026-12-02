package homework.h14;

// https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/
public class T1 {
  public String removeDuplicates(String input) {
    StringBuilder stack = new StringBuilder();
    for (int i = 0; i < input.length(); i++) {
      char current = input.charAt(i);
      int length = stack.length();
      if (length > 0 && stack.charAt(length - 1) == current) {
        stack.deleteCharAt(length - 1);
      } else {
        stack.append(current);
      }
    }
    return stack.toString();
  }
}
