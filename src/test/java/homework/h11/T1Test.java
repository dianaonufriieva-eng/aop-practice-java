package homework.h11;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solver = new T1();

  @Test
  void returnsTwoForExampleOne() {
    assertThat(solver.missingNumber(new int[] {3, 0, 1})).isEqualTo(2);
  }

  @Test
  void returnsTwoForExampleTwo() {
    assertThat(solver.missingNumber(new int[] {0, 1})).isEqualTo(2);
  }

  @Test
  void returnsEightForExampleThree() {
    assertThat(solver.missingNumber(new int[] {9, 6, 4, 2, 3, 5, 7, 0, 1})).isEqualTo(8);
  }

  @Test
  void returnsZeroForEmptyInput() {
    assertThat(solver.missingNumber(new int[] {})).isZero();
  }

  @Test
  void returnsOneWhenSingleElementIsZero() {
    assertThat(solver.missingNumber(new int[] {0})).isEqualTo(1);
  }

  @Test
  void returnsZeroWhenSingleElementIsOne() {
    assertThat(solver.missingNumber(new int[] {1})).isZero();
  }

  @Test
  void returnsMaxValueForMaxAllowedArraySize() {
    int length = 10_000;
    int[] nums = new int[length];
    for (int i = 0; i < length; i++) {
      nums[i] = i;
    }
    assertThat(solver.missingNumber(nums)).isEqualTo(10_000);
  }

  @Test
  void returnsMiddleMissingNumberForMaxAllowedArraySize() {
    int length = 10_000;
    int missingTarget = 5_432;
    int[] nums = new int[length];
    for (int i = 0; i < length; i++) {
      nums[i] = (i < missingTarget) ? i : i + 1;
    }
    assertThat(solver.missingNumber(nums)).isEqualTo(missingTarget);
  }
}
