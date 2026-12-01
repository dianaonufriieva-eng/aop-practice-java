package homework.h12;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solver = new T1();

  @Test
  void matchesFirstLeetCodeExample() {
    assertThat(solver.heightChecker(new int[] {1, 1, 4, 2, 1, 3})).isEqualTo(3);
  }

  @Test
  void matchesSecondLeetCodeExample() {
    assertThat(solver.heightChecker(new int[] {5, 1, 2, 3, 4})).isEqualTo(5);
  }

  @Test
  void matchesThirdLeetCodeExample() {
    assertThat(solver.heightChecker(new int[] {1, 2, 3, 4, 5})).isEqualTo(0);
  }

  @Test
  void returnsZeroForEmptyArray() {
    assertThat(solver.heightChecker(new int[0])).isEqualTo(0);
  }

  @Test
  void returnsZeroForSingleElementAtMinBound() {
    assertThat(solver.heightChecker(new int[] {1})).isEqualTo(0);
  }

  @Test
  void returnsZeroForSingleElementAtMaxBound() {
    assertThat(solver.heightChecker(new int[] {100})).isEqualTo(0);
  }

  @Test
  void countsMismatchesForMinAndMaxBounds() {
    assertThat(solver.heightChecker(new int[] {100, 1, 100, 1})).isEqualTo(2);
  }

  @Test
  void countsAllMismatchesForMaxLengthReversedArray() {
    int[] heights = new int[100];
    for (int i = 0; i < heights.length; i++) {
      heights[i] = 100 - i;
    }

    assertThat(solver.heightChecker(heights)).isEqualTo(100);
  }
}
