package com.arith.demo.endpoint.rest.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.arith.demo.PojaApplication;
import com.arith.demo.conf.FacadeIT;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(
    classes = PojaApplication.class,
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ArithmeticControllerIT extends FacadeIT {

  @LocalServerPort private int port;

  @Autowired private TestRestTemplate restTemplate;

  private String buildUrl(String endpoint, String params) {
    return "http://localhost:" + port + endpoint + "?" + params;
  }

  // ==================== ADDITION ====================
  @Test
  void add_two_positive_numbers_ok() {
    String url = buildUrl("/add", "a=5&b=3");
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(8.0, response.getBody());
  }

  @Test
  void add_with_negative_number_returns_error() {
    String url = buildUrl("/add", "a=-4&b=10");
    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
    assertTrue(response.getStatusCode().isError());
  }

  // ==================== SOUSTRACTION ====================

  @Test
  void subtract_where_a_greater_than_b_ok() {
    String url = buildUrl("/subtract", "a=10&b=4");
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(6.0, response.getBody());
  }

  @Test
  void subtract_where_a_equals_b_ok() {
    String url = buildUrl("/subtract", "a=5&b=5");
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(0.0, response.getBody());
  }

  @Test
  void subtract_where_a_less_than_b_returns_error() {
    String url = buildUrl("/subtract", "a=3&b=8");
    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
    assertTrue(response.getStatusCode().isError());
  }

  @Test
  void subtract_with_negative_number_returns_error() {
    String url = buildUrl("/subtract", "a=10&b=-3");
    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
    assertTrue(response.getStatusCode().isError());
  }

  // ==================== MULTIPLICATION ====================
  @Test
  void multiply_two_positive_numbers_ok() {
    String url = buildUrl("/multiply", "a=6&b=7");
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(42.0, response.getBody());
  }

  @Test
  void multiply_by_zero_returns_zero_ok() {
    String url = buildUrl("/multiply", "a=9&b=0");
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(0.0, response.getBody());
  }

  @Test
  void multiply_with_negative_number_returns_error() {
    String url = buildUrl("/multiply", "a=-3&b=5");
    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
    assertTrue(response.getStatusCode().isError());
  }

  // ==================== DIVISION ====================

  @Test
  void divide_two_numbers_ok() {
    String url = buildUrl("/divide", "a=10&b=2");
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(5.0, response.getBody());
  }

  @Test
  void divide_by_zero_returns_error() {
    String url = buildUrl("/divide", "a=10&b=0");
    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
    assertTrue(response.getStatusCode().isError());
  }
}
