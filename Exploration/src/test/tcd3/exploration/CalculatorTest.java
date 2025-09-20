package tcd3.exploration;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    @Test
    @DisplayName("Calculator.add with two numbers returns sum")
	void addWithTwoNumberReturnSum() {
        // arrange
        Calculator sut = new Calculator(); // sut = system under test
        double a = 2, b = 3, expected = 5;

        // act
        double result = sut.add(a, b);

        // assert
        assertEquals(expected, result);
    }

    @ParameterizedTest(name = "x = {0}, y = {1}, expected = {2}")
    @CsvSource({"0,0,0", "1, 1, 0", "5, 3, 2"})
    @DisplayName("Calculator.subtract with two numbers returns difference")
    void subtractWithTwoNumberReturnDifference(double a, double b, double expected) {
        Calculator sut = new Calculator(); // sut = system under test
        double result = sut.subtract(a, b);
        assertEquals(expected, result);
    }

    @ParameterizedTest(name = "x = {0}, y = {1}, expected = {2}")
    @CsvSource({"1,1,1", "1, 2, 0.5"})
    @DisplayName("Calculator.divide with two numbers returns quotient")
    void divideWithTwoNumberReturnDifference(double a, double b, double expected) {
        Calculator sut = new Calculator(); // sut = system under test
        double result = sut.divide(a, b);
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Calculator.divide with denominator is zero throws Exception")
    void divideWithDenominatorIsZeroThrowsIllegalArgumentException() {
        Calculator sut = new Calculator();
        assertThrows(Exception.class, () -> {sut.divide(0.0, 0.0);});
    }
}
