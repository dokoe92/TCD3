package tcd3.exploration;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FormatterTest {

    @ParameterizedTest
    @ValueSource(strings = {"a", "abc"})
    @NullAndEmptySource
    void capitalizeWithStringReturnsCapitalizedString(String s) {
        Formatter sut = new Formatter();
        String expected;
        if (s == null || s.isEmpty()) {
            expected = s;
        } else {
            expected = s.toUpperCase();
        }
        String result = sut.capitalize(s);
        assertEquals(expected, result);
    }
}
