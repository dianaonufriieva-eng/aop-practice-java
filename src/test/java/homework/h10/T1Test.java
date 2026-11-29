package homework.h10;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  private final T1 solution = new T1();

  @Test
  void returnsFirstCharacterForMinimumInput() {
    assertThat(solution.kthCharacter(1)).isEqualTo('a');
  }

  @Test
  void returnsExpectedCharacterForFirstExample() {
    assertThat(solution.kthCharacter(5)).isEqualTo('b');
  }

  @Test
  void returnsExpectedCharacterForSecondExample() {
    assertThat(solution.kthCharacter(10)).isEqualTo('c');
  }

  @Test
  void returnsExpectedCharacterForPowerOfTwoPosition() {
    assertThat(solution.kthCharacter(16)).isEqualTo('e');
  }

  @Test
  void returnsExpectedCharacterForMaximumInput() {
    assertThat(solution.kthCharacter(500)).isEqualTo('h');
  }
}
