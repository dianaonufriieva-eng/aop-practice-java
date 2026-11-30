package homework.h11;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solver = new T2();

  @Test
  void returnsThreeForExampleOne() {
    assertThat(solver.majorityElement(new int[] {3, 2, 3})).isEqualTo(3);
  }

  @Test
  void returnsTwoForExampleTwo() {
    assertThat(solver.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2})).isEqualTo(2);
  }

  @Test
  void throwsExceptionForEmptyInput() {
    assertThatThrownBy(() -> solver.majorityElement(new int[] {}))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void returnsOnlyElementForSingleElementInput() {
    assertThat(solver.majorityElement(new int[] {42})).isEqualTo(42);
  }

  @Test
  void returnsMinAllowedValueWhenMajority() {
    int minValue = -1_000_000_000;
    int maxValue = 1_000_000_000;
    assertThat(solver.majorityElement(new int[] {minValue, maxValue, minValue}))
        .isEqualTo(minValue);
  }

  @Test
  void returnsMaxAllowedValueWhenMajority() {
    int minValue = -1_000_000_000;
    int maxValue = 1_000_000_000;
    assertThat(solver.majorityElement(new int[] {maxValue, minValue, maxValue}))
        .isEqualTo(maxValue);
  }

  @Test
  void returnsMajorityElementAfterCandidateReset() {
    assertThat(solver.majorityElement(new int[] {1, 2, 3, 3, 3})).isEqualTo(3);
  }

  @Test
  void returnsMajorityElementForMaxAllowedArraySize() {
    int length = 50_000;
    int[] nums = new int[length];
    for (int i = 0; i < 24_999; i++) {
      nums[i] = 1;
    }
    for (int i = 24_999; i < length; i++) {
      nums[i] = 2;
    }
    assertThat(solver.majorityElement(nums)).isEqualTo(2);
  }
}
