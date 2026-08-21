package io.exevra.demo;

final class GreetingFormatter {
  private GreetingFormatter() {}

  static String messageFor(String name) {
    return "Hello, " + name + "!";
  }
}
