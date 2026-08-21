package io.exevra.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GreetingControllerTest {
  private final GreetingController controller = new GreetingController();

  @Test
  void returnsDefaultGreeting() throws Exception {
    assertEquals("Hello, World!", controller.greeting("World").get("message"));
  }

  @Test
  void returnsNamedGreeting() throws Exception {
    assertEquals("Hello, Ada!", controller.greeting("Ada").get("message"));
  }
}
