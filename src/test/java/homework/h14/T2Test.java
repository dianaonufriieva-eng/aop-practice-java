package homework.h14;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class T2Test {
  @Test
  void behavesLikeFifoQueueInExampleOne() {
    T2 queue = new T2();
    queue.push(1);
    queue.push(2);

    assertThat(queue.peek()).isEqualTo(1);
    assertThat(queue.pop()).isEqualTo(1);
    assertThat(queue.empty()).isFalse();
  }

  @Test
  void returnsTrueWhenQueueIsNewlyCreated() {
    T2 queue = new T2();

    assertThat(queue.empty()).isTrue();
  }

  @Test
  void handlesSingleElementWithMinimumValue() {
    T2 queue = new T2();
    queue.push(1);

    assertThat(queue.empty()).isFalse();
    assertThat(queue.peek()).isEqualTo(1);
    assertThat(queue.pop()).isEqualTo(1);
    assertThat(queue.empty()).isTrue();
  }

  @Test
  void handlesMaximumAllowedValue() {
    T2 queue = new T2();
    queue.push(9);

    assertThat(queue.peek()).isEqualTo(9);
    assertThat(queue.pop()).isEqualTo(9);
    assertThat(queue.empty()).isTrue();
  }

  @Test
  void preservesOrderAcrossInterleavedOperations() {
    T2 queue = new T2();
    queue.push(1);
    queue.push(2);

    assertThat(queue.pop()).isEqualTo(1);
    assertThat(queue.empty()).isFalse();

    queue.push(3);

    assertThat(queue.peek()).isEqualTo(2);
    assertThat(queue.empty()).isFalse();
    assertThat(queue.pop()).isEqualTo(2);
    assertThat(queue.pop()).isEqualTo(3);
    assertThat(queue.empty()).isTrue();
  }

  @Test
  void handlesMaximumNumberOfCalls() {
    T2 queue = new T2();
    for (int i = 0; i < 50; i++) {
      queue.push((i % 9) + 1);
    }

    for (int i = 0; i < 50; i++) {
      assertThat(queue.pop()).isEqualTo((i % 9) + 1);
    }

    assertThat(queue.empty()).isTrue();
  }
}
