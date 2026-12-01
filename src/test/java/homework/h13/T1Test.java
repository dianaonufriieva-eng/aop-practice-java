package homework.h13;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsFourForExampleOne() {
    int result = solution.firstBadVersion(5, version -> version >= 4);
    assertThat(result).isEqualTo(4);
  }

  @Test
  void returnsOneForExampleTwoWithSingleVersion() {
    int result = solution.firstBadVersion(1, version -> version >= 1);
    assertThat(result).isEqualTo(1);
  }

  @Test
  void returnsOneWhenFirstVersionIsBad() {
    int result = solution.firstBadVersion(10, version -> version >= 1);
    assertThat(result).isEqualTo(1);
  }

  @Test
  void returnsTotalVersionsWhenLastVersionIsBad() {
    int result = solution.firstBadVersion(10, version -> version >= 10);
    assertThat(result).isEqualTo(10);
  }

  @Test
  void handlesMaxIntBoundaryWithoutOverflow() {
    int result =
        solution.firstBadVersion(Integer.MAX_VALUE, version -> version >= Integer.MAX_VALUE - 1);
    assertThat(result).isEqualTo(Integer.MAX_VALUE - 1);
  }

  @Test
  void returnsMaxIntWhenLastVersionIsBadAtMaxBoundary() {
    int result =
        solution.firstBadVersion(Integer.MAX_VALUE, version -> version >= Integer.MAX_VALUE);
    assertThat(result).isEqualTo(Integer.MAX_VALUE);
  }
}
