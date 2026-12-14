package lecture.excursion.junit;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("Calculator Test Class")
class CalculatorTest {

  private Calculator calc;

  @BeforeAll
  static void beforeAll() {
    System.out.println("Before All - Arrange für alle Tests");
  }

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

  @AfterAll
  static void tearDonwAll() {
    System.out.println("After All - Tear Down für alle Tests");
  }

  @Nested
  @DisplayName("Add-Method Test Cases")
  class AddTestCases{

    @BeforeEach
    void setUp() {
      System.out.println("setUp Add-Test Cases - BeforeEach Methode");
    }

    @AfterEach
    void tearDown() {
      System.out.println("teardown Add-Test Cases - AfterEach Methode");
    }

    @Test
    @DisplayName("simple add Test")
    void add() {
      System.out.println("add - Test Methode");

      // Arrange


      // Act
      double result = calc.add(1,2);

      // Assert
      Assertions.assertEquals(3.0, result);
    }

    @Test
    @DisplayName("simple add Test with large numbers")
    void addLargeNumbers() {
      System.out.println("addLargeNumbers - Test Methode");

      // Arrange

      // Act
      double result = calc.add(1_000_000,2_000_000);

      // Assert
      Assertions.assertEquals(3000000.0, result);
    }

    @Test
    @DisplayName("simple add Test with negative numbers")
    void addNegativeNumbers() {
      System.out.println("addNegativeNumbers - Test Methode");

      // Arrange

      // Act
      double result = calc.add(-5,-7.0);

      // Assert
      Assertions.assertEquals(-12.0, result);
    }

  }

  @Nested
  @DisplayName("Multiply-Method Test Cases")
  class MultiplyTestCases{

    @RepeatedTest(10)
    @DisplayName("simple multiply Test")
    void multiply() {
      System.out.println("multiply - Test Methode");
      // Arrange

      // Act
      double result = calc.multiply(2,2);

      // Assert
      Assertions.assertEquals(4.0, result);
    }

    @ParameterizedTest(name="{0} multiply {1} expected {2}")
    @CsvSource({  "2.0, 2.0, 4.0",
                  "5,3,15",
                  "10000000, 0, 0.0",
                  "-5.0, 2.0, -10.0" })
    @DisplayName("Parameterized Multiply Test")
    void multiplyParameterizedTest(double numberA, double numberB, double expectedResult){
      // Arrange

      // Act
      double result = calc.multiply(numberA,numberB);

      // Assert
      Assertions.assertEquals(expectedResult, result);

    }
  }

  @Nested
  @DisplayName("Subtract-Method Test Cases")
  class SubractTestCases {

    @RepeatedTest(10)
    @DisplayName("simple subtract Test")
    void subtract() {
      // Arrange

      // Act
      double result = calc.subtract(1,2);

      // Assert
      Assertions.assertEquals(-1.0, result);
    }

  }

}