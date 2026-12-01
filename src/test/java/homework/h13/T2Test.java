package homework.h13;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class T2Test {

  private final T2 solution = new T2();

  @Test
  void returnsThreeForExampleOne() {
    int result = solution.maximumCount(new int[] {-2, -1, -1, 1, 2, 3});
    assertThat(result).isEqualTo(3);
  }

  @Test
  void returnsThreeForExampleTwoWithZeros() {
    int result = solution.maximumCount(new int[] {-3, -2, -1, 0, 0, 1, 2});
    assertThat(result).isEqualTo(3);
  }

  @Test
  void returnsFourForExampleThreeAllPositives() {
    int result = solution.maximumCount(new int[] {5, 20, 66, 1314});
    assertThat(result).isEqualTo(4);
  }

  @Test
  void returnsZeroForEmptyArray() {
    int result = solution.maximumCount(new int[] {});
    assertThat(result).isEqualTo(0);
  }

  @Test
  void returnsOneForSingleNegativeMinBoundary() {
    int result = solution.maximumCount(new int[] {-2000});
    assertThat(result).isEqualTo(1);
  }

  @Test
  void returnsOneForSinglePositiveMaxBoundary() {
    int result = solution.maximumCount(new int[] {2000});
    assertThat(result).isEqualTo(1);
  }

  @Test
  void returnsZeroForArrayOfZeros() {
    int result = solution.maximumCount(new int[] {0, 0, 0});
    assertThat(result).isEqualTo(0);
  }

  @Test
  void returnsLengthForAllNegatives() {
    int result = solution.maximumCount(new int[] {-5, -3, -1});
    assertThat(result).isEqualTo(3);
  }

  @Test
  void handlesMaxLengthBoundaryArray() {
    int[] nums = new int[2000];
    for (int i = 0; i < 1200; i++) {
      nums[i] = -2000;
    }
    for (int i = 1200; i < 2000; i++) {
      nums[i] = 2000;
    }

    int result = solution.maximumCount(nums);
    assertThat(result).isEqualTo(1200);
  }
}
