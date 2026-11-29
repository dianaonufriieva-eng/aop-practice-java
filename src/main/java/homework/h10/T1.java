package homework.h10;

// https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/
public class T1 {

  public char kthCharacter(int targetPosition) {
    if (targetPosition == 1) {
      return 'a';
    }
    int halfLength = Integer.highestOneBit(targetPosition - 1);
    char previous = kthCharacter(targetPosition - halfLength);
    return (char) ('a' + (previous - 'a' + 1) % 26);
  }
}
