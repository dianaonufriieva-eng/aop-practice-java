package homework.h10;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  private final T2 solution = new T2();

  @Test
  void reversesOddLengthArrayFromFirstExample() {
    char[] input = {'h', 'e', 'l', 'l', 'o'};
    solution.reverseString(input);
    assertThat(input).containsExactly('o', 'l', 'l', 'e', 'h');
  }

  @Test
  void reversesEvenLengthArrayFromSecondExample() {
    char[] input = {'H', 'a', 'n', 'n', 'a', 'h'};
    solution.reverseString(input);
    assertThat(input).containsExactly('h', 'a', 'n', 'n', 'a', 'H');
  }

  @Test
  void leavesSingleCharacterArrayUnchanged() {
    char[] input = {'a'};
    solution.reverseString(input);
    assertThat(input).containsExactly('a');
  }

  @Test
  void leavesEmptyArrayUnchanged() {
    char[] input = {};
    solution.reverseString(input);
    assertThat(input).isEmpty();
  }

  @Test
  void reversesMaximumLengthArray() {
    int maxLength = 100_000;
    char[] input = new char[maxLength];
    char[] expected = new char[maxLength];
    for (int i = 0; i < maxLength; i++) {
      char value = (char) (' ' + (i % 95));
      input[i] = value;
      expected[maxLength - 1 - i] = value;
    }
    solution.reverseString(input);
    assertThat(input).containsExactly(expected);
  }
}
