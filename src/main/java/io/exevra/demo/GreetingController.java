package io.exevra.demo;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class GreetingController {
  @GetMapping("/greeting")
  Map<String, String> greeting(@RequestParam(defaultValue = "World") String name) {
    return Map.of("message", GreetingFormatter.messageFor(name));
  }
}
