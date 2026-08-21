package io.exevra.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GreetingFormatterTest {
  @Test
  void formatsGreeting() {
    assertEquals("Hello, Lin!", GreetingFormatter.messageFor("Lin"));
  }

  @Test
  void preservesWhitespace() {
    assertEquals("Hello, Ada Lovelace!", GreetingFormatter.messageFor("Ada Lovelace"));
  }
}
