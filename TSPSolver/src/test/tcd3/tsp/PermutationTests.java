package tcd3.tsp;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import java.util.*;
import java.util.stream.*;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class PermutationTests {

    @ParameterizedTest(name = "length = {0}")
    @DisplayName("Permutation.ctor when length > 1 return valid permutation")
    @ValueSource(ints = {2, 10})
    void ctorWhenLengthIsValidReturnsPermutation(int length) {
        int[] expected = IntStream.range(0, length).toArray();
        Permutation sut = new Permutation(length);
        assertThat(sut.getValues()).containsExactlyInAnyOrder(expected);
    }

    @ParameterizedTest(name = "length = {0}")
    @DisplayName("Permutation.ctor when length <= 1 throws Exception")
    @ValueSource(ints = {1, 0, -1})
    void ctorWhenLengthIsInvalidThrowsException(int invalidLength) {
        assertThrows(IllegalArgumentException.class, () -> new Permutation(invalidLength));
    }

    @ParameterizedTest(name = "values = {0}")
    @DisplayName("Permutation.ctor when values are valid returns permutation")
    @MethodSource
    void ctorWhenValuesAreValidReturnsPermutation(int[] value) {
        Permutation sut = new Permutation(value);
        assertArrayEquals(value, sut.getValues());
    }

    static Stream<Arguments> ctorWhenValuesAreValidReturnsPermutation() {
        return Stream.of(
                Arguments.of(new int[]{0, 1}),
                Arguments.of(new int[]{2, 1, 0}),
                Arguments.of(new int[]{5, 3, 2, 0, 1, 4})
        );
    }

    @ParameterizedTest(name = "values = {0}")
    @DisplayName("Permutation.ctor when values are invalid throws exception")
    @MethodSource
    @NullAndEmptySource
    void ctorWhenValuesAreInvalidReturnsPermutation(int[] value) {
        assertThrows(IllegalArgumentException.class, () -> new Permutation(value));
    }

    static Stream<Arguments> ctorWhenValuesAreInvalidReturnsPermutation() {
        return Stream.of(
                Arguments.of(new int[]{0}),
                Arguments.of(new int[]{0, 0}),
                Arguments.of(new int[]{-1, 0, 1}),
                Arguments.of(new int[]{1, 2, 3}),
                Arguments.of(new int[]{0, 2, 3})
        );
    }

    @Test
    void getValuesReturnsClonedValues() {
        Permutation sut = new Permutation(10);

        int[] values1 = sut.getValues();
        int[] values2 = sut.getValues();

        assertNotSame(values1, values2);
    }

    @Test
    void createRandomWhenLengthIsValidReturnsRandomPermutation() {
        TSPSolver.random = new RandomStub<>(List.of(3, 1, 0, 1));
        int[] expected = new int[] {3, 2, 1, 4, 0};
        Permutation sut = Permutation.createRandom(5);
        assertArrayEquals(expected, sut.getValues());
    }

    @ParameterizedTest(name = "length = {0}")
    @DisplayName("Permutation.createRandom when length <= 1 throws Exception")
    @ValueSource(ints = {0, -1})
    void createRandomWhenLengthIsInvalidThrowsException(int invalidLength) {
        assertThrows(IllegalArgumentException.class, () -> Permutation.createRandom(invalidLength));
    }

    @ParameterizedTest(name = "length = {0}")
    @DisplayName("Permutation.createRandom when length <= 1 throws Exception")
    @CsvSource({
            "3, '[0, 1, 2]'",

    })
    void toStringContainsAllValues(int length, String expected) {
        Permutation sut = new Permutation(length);
        assertEquals(expected, sut.toString());
    }
}
