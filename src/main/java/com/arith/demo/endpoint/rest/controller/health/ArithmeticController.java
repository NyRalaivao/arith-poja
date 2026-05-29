package com.arith.demo.endpoint.rest.controller.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ArithmeticController {

  @GetMapping("/add")
  public double add(@RequestParam double a, @RequestParam double b) {
    if (a < 0 || b < 0) {
      throw new IllegalArgumentException("Both operands must be positive numbers");
    }
    return a + b;
  }

  @GetMapping("/subtract")
  public double subtract(@RequestParam double a, @RequestParam double b) {
    if (a < 0 || b < 0) {
      throw new IllegalArgumentException("Both operands must be positive numbers");
    }
    if (a < b) {
      throw new IllegalArgumentException("a must be greater than or equal to b");
    }
    return a - b;
  }

  @GetMapping("/multiply")
  public double multiply(@RequestParam double a, @RequestParam double b) {
    if (a < 0 || b < 0) {
      throw new IllegalArgumentException("Both operands must be positive numbers");
    }
    return a * b;
  }

  @GetMapping("/divide")
  public double divide(@RequestParam double a, @RequestParam double b) {
    if (b == 0) {
      throw new IllegalArgumentException("Division by zero is not allowed");
    }
    return a / b;
  }
}
