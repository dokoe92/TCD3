package tcd3.tsp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

public class SolutionTests {

    @Test
    void ctorWhenSolutionDataIsNullThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new Solution<>(null, 1));
    }

    @ParameterizedTest
    @MethodSource
    void ctorWhenQualityIsNotAValidNumberThrowException(Double d) {
        assertThrows(IllegalArgumentException.class, () -> new Solution<>(new Object(), d));
    }

    static Stream<Arguments> ctorWhenQualityIsNotAValidNumberThrowException() {
        return Stream.of(
                Arguments.of(Double.NEGATIVE_INFINITY),
                Arguments.of(Double.POSITIVE_INFINITY),
                Arguments.of(Double.NaN)
        );
    }

    @ParameterizedTest
    @MethodSource
    void ctorWhenSolutionDataAndQualityValidReturnSolutiony(Object solutionData, double quality) {
        assertDoesNotThrow(() -> new Solution<>(solutionData, quality));
    }

    static Stream<Arguments> ctorWhenSolutionDataAndQualityValidReturnSolutiony() {
        return Stream.of(
                Arguments.of("abc", 1.0),
                Arguments.of(new ArrayList<>(), 0.0),
                Arguments.of(new Object(), -5.5)
        );
    }

    @ParameterizedTest
    @MethodSource
    void compareToSolutionAComparedWithSolutionBReturnsNegative(Solution<Object> solutionA, Solution<Object> solutionB) {
        assertThat(solutionA.compareTo(solutionB)).isLessThan(0);
    }

    static Stream<Arguments> compareToSolutionAComparedWithSolutionBReturnsNegative() {
        return Stream.of(
                Arguments.of(new Solution<>(new Object(), 1), new Solution<>(new Object(), 2)),
                Arguments.of(new Solution<>(new Object(), 0.1), new Solution<>(new Object(), 0.2)),
                Arguments.of(new Solution<>(new Object(), -1), new Solution<>(new Object(), 0)),
                Arguments.of(new Solution<>(new Object(), -2), new Solution<>(new Object(), -1))

        );
    }


    @ParameterizedTest
    @MethodSource
    void compareToSolutionAComparedWithSolutionBReturnsPositive(Solution<Object> solutionA, Solution<Object> solutionB) {
        assertThat(solutionA.compareTo(solutionB)).isGreaterThan(0);
    }

    static Stream<Arguments> compareToSolutionAComparedWithSolutionBReturnsPositive() {
        return Stream.of(
                Arguments.of(new Solution<>(new Object(), 2), new Solution<>(new Object(), 1)),
                Arguments.of(new Solution<>(new Object(), 0.2), new Solution<>(new Object(), 0.1)),
                Arguments.of(new Solution<>(new Object(), 0), new Solution<>(new Object(), -1)),
                Arguments.of(new Solution<>(new Object(), -1), new Solution<>(new Object(), -2))

        );
    }

    @ParameterizedTest
    @MethodSource
    void compareToSolutionAComparedWithSolutionBReturnsZero(Solution<Object> solutionA, Solution<Object> solutionB) {
        assertThat(solutionA.compareTo(solutionB)).isZero();
    }

    static Stream<Arguments> compareToSolutionAComparedWithSolutionBReturnsZero() {
        return Stream.of(
                Arguments.of(new Solution<>(new Object(), 2), new Solution<>(new Object(), 2)),
                Arguments.of(new Solution<>(new Object(), 0.1), new Solution<>(new Object(), 0.1)),
                Arguments.of(new Solution<>(new Object(), -1), new Solution<>(new Object(), -1)),
                Arguments.of(new Solution<>(new Object(), -2), new Solution<>(new Object(), -2)),
                Arguments.of(new Solution<>(new Object(), 0), new Solution<>(new Object(), 0))
        );
    }

    @Test
    void getQualityReturnsCorrectValue() {
        double quality = 1.234;
        Solution<String> sut = new Solution<>("abc", quality);
        assertEquals(quality, sut.getQuality());
    }

    @Test
    void getSolutionDataReturnsCorrectStringObject() {
        String data = "abc";
        Solution<String> sut = new Solution<>(data, 1.234);
        assertEquals(data, sut.getSolutionData());
    }

    @Test
    void getSolutionDataReturnsCorrectListObject() {
        List<Integer> list = List.of(1, 2, 3);
        Solution<List<Integer>> sut = new Solution<>(list, 5.0);
        assertEquals(list, sut.getSolutionData());
        assertEquals(5.0, sut.getQuality());
    }

    @Test
    void toStringFormatsCorrectlyForStringData() {
        Solution<String> sut = new Solution<>("abc", 1.23456);
        assertEquals("1,235   abc", sut.toString());
    }

    @Test
    void toStringFormatsCorrectlyForListData() {
        List<Integer> list = List.of(1, 2, 3);
        Solution<List<Integer>> sut = new Solution<>(list, 0.5);
        assertEquals("0,500   [1, 2, 3]", sut.toString());
    }

}


