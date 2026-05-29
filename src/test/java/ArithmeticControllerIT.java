import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.arith.demo.conf.FacadeIT;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class ArithmeticControllerIT extends FacadeIT {

  @Autowired private TestRestTemplate restTemplate;

  private String buildUrl(String endpoint, String params) {
    return "http://localhost:" + endpoint + "?" + params;
  }

  // ==================== ADDITION ====================

  @Test
  void add_two_positive_numbers_ok() {
    // Arrange
    String url = buildUrl("/add", "a=5&b=3");

    // Act
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);

    // Assert
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(8.0, response.getBody());
  }

  @Test
  void add_with_negative_number_returns_error() {
    // Arrange
    String url = buildUrl("/add", "a=-4&b=10");

    // Act
    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

    // Assert
    assertTrue(response.getStatusCode().isError());
  }

  // ==================== SOUSTRACTION ====================

  @Test
  void subtract_where_a_greater_than_b_ok() {
    // Arrange — a=10, b=4 : respecte la contrainte a > b, tous positifs
    String url = buildUrl("/subtract", "a=10&b=4");

    // Act
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);

    // Assert
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(6.0, response.getBody());
  }

  @Test
  void subtract_where_a_equals_b_ok() {
    // Arrange — a=5, b=5 : a >= b est valide
    String url = buildUrl("/subtract", "a=5&b=5");

    // Act
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);

    // Assert
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(0.0, response.getBody());
  }

  @Test
  void subtract_where_a_less_than_b_returns_error() {
    // Arrange — a=3 < b=8 : viole la contrainte a >= b
    String url = buildUrl("/subtract", "a=3&b=8");

    // Act
    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

    // Assert
    assertTrue(response.getStatusCode().isError());
  }

  @Test
  void subtract_with_negative_number_returns_error() {
    // Arrange — b est négatif : viole la contrainte nombres positifs
    String url = buildUrl("/subtract", "a=10&b=-3");

    // Act
    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

    // Assert
    assertTrue(response.getStatusCode().isError());
  }

  // ==================== MULTIPLICATION ====================

  @Test
  void multiply_two_positive_numbers_ok() {
    // Arrange
    String url = buildUrl("/multiply", "a=6&b=7");

    // Act
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);

    // Assert
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(42.0, response.getBody());
  }

  @Test
  void multiply_by_zero_returns_zero_ok() {
    // Arrange — 0 est considéré positif (non négatif), donc valide
    String url = buildUrl("/multiply", "a=9&b=0");

    // Act
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);

    // Assert
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(0.0, response.getBody());
  }

  @Test
  void multiply_with_negative_number_returns_error() {
    // Arrange — a est négatif : viole la contrainte nombres positifs
    String url = buildUrl("/multiply", "a=-3&b=5");

    // Act
    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

    // Assert
    assertTrue(response.getStatusCode().isError());
  }

  // ==================== DIVISION ====================

  @Test
  void divide_two_numbers_ok() {
    // Arrange
    String url = buildUrl("/divide", "a=10&b=2");

    // Act
    ResponseEntity<Double> response = restTemplate.getForEntity(url, Double.class);

    // Assert
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(5.0, response.getBody());
  }

  @Test
  void divide_by_zero_returns_error() {
    // Arrange
    String url = buildUrl("/divide", "a=10&b=0");

    // Act
    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

    // Assert
    assertTrue(response.getStatusCode().isError());
  }
}
