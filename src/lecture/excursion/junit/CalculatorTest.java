package lecture.excursion.junit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

  private Calculator calc;

  @BeforeEach
  void setUp() {
    System.out.println("setUp - BeforeEach Methode");

    // Arrange
    calc = new Calculator();
  }

  @AfterEach
  void tearDown() {
    System.out.println("tearDown - AfterEach Methode");

    calc = null;
  }

  @Test
  void add() {
    System.out.println("add - Test Methode");

    // Arrange


    // Act
    double result = calc.add(1,2);

    // Assert
    Assertions.assertEquals(3.0, result);

  }

  @Test
  void addLargeNumbers() {
    System.out.println("addLargeNumbers - Test Methode");

    // Arrange

    // Act
    double result = calc.add(1_000_000,2_000_000);

    // Assert
    Assertions.assertEquals(3000000.0, result);
  }
}