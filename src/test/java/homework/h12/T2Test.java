package homework.h12;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solver = new T2();

  @Test
  void matchesFirstLeetCodeExample() {
    int[] arr1 = {2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19};
    int[] arr2 = {2, 1, 4, 3, 9, 6};

    assertThat(solver.relativeSortArray(arr1, arr2))
        .containsExactly(2, 2, 2, 1, 4, 3, 3, 9, 6, 7, 19);
  }

  @Test
  void matchesSecondLeetCodeExample() {
    int[] arr1 = {28, 6, 22, 8, 44, 17};
    int[] arr2 = {22, 28, 8, 6};

    assertThat(solver.relativeSortArray(arr1, arr2)).containsExactly(22, 28, 8, 6, 17, 44);
  }

  @Test
  void returnsEmptyArrayForEmptyInputs() {
    assertThat(solver.relativeSortArray(new int[0], new int[0])).isEmpty();
  }

  @Test
  void returnsSingleElementAtMinBound() {
    assertThat(solver.relativeSortArray(new int[] {0}, new int[] {0})).containsExactly(0);
  }

  @Test
  void returnsSingleElementAtMaxBound() {
    assertThat(solver.relativeSortArray(new int[] {1000}, new int[] {1000})).containsExactly(1000);
  }

  @Test
  void sortsAllElementsWhenNoRemainingElementsExist() {
    int[] arr1 = {1000, 0, 500, 0};
    int[] arr2 = {500, 1000, 0};

    assertThat(solver.relativeSortArray(arr1, arr2)).containsExactly(500, 1000, 0, 0);
  }

  @Test
  void sortsRemainingElementsInAscendingOrder() {
    int[] arr1 = {1000, 0, 50, 10, 50};
    int[] arr2 = {50};

    assertThat(solver.relativeSortArray(arr1, arr2)).containsExactly(50, 50, 0, 10, 1000);
  }

  @Test
  void sortsMaxLengthArrayCorrectly() {
    int[] arr1 = new int[1000];
    int[] arr2 = {999, 500, 0};
    int[] expected = new int[1000];

    for (int i = 0; i < 1000; i++) {
      arr1[i] = 999 - i;
    }

    expected[0] = 999;
    expected[1] = 500;
    expected[2] = 0;
    int writeIndex = 3;
    for (int i = 1; i < 1000; i++) {
      if (i != 500 && i != 999) {
        expected[writeIndex++] = i;
      }
    }

    assertThat(solver.relativeSortArray(arr1, arr2)).containsExactly(expected);
  }
}
