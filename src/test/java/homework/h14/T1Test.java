package homework.h14;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class T1Test {
  private final T1 solution = new T1();

  @Test
  void removesAdjacentDuplicatesInExampleOne() {
    assertThat(solution.removeDuplicates("abbaca")).isEqualTo("ca");
  }

  @Test
  void removesAdjacentDuplicatesInExampleTwo() {
    assertThat(solution.removeDuplicates("azxxzy")).isEqualTo("ay");
  }

  @Test
  void returnsSameStringForSingleCharacter() {
    assertThat(solution.removeDuplicates("a")).isEqualTo("a");
  }

  @Test
  void returnsEmptyStringForEmptyInput() {
    assertThat(solution.removeDuplicates("")).isEqualTo("");
  }

  @Test
  void returnsEmptyStringWhenAllCharactersCancel() {
    assertThat(solution.removeDuplicates("abba")).isEqualTo("");
  }

  @Test
  void returnsOriginalStringWhenNoDuplicatesExist() {
    assertThat(solution.removeDuplicates("abcdef")).isEqualTo("abcdef");
  }

  @Test
  void handlesMaximumConstraintLengthWithAllDuplicates() {
    String input = "a".repeat(100_000);
    assertThat(solution.removeDuplicates(input)).isEmpty();
  }

  @Test
  void handlesMaximumConstraintLengthWithoutDuplicates() {
    String input = "ab".repeat(50_000);
    assertThat(solution.removeDuplicates(input)).isEqualTo(input);
  }
}
