package tcd3.tsp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RandomSelectorTests {

    private RandomSelector<Integer> selector;
    private List<Solution<Integer>> solutions;

    @BeforeEach
    void setUp() {
        selector = new RandomSelector<>();
        solutions = List.of(new Solution<>(1, 1), new Solution<>(2, 2), new Solution<>(3, 3));
        TSPSolver.random = new RandomStub<>(List.of(3, 1, 0, 1));
    }

    @Test
    void selectWhenSolutionsNullThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> selector.select(null, 1));
    }

    @Test
    void selectWhenSolutionsIsEmptyThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> selector.select(new ArrayList<>(), 2));
    }

    @Test
    void selectWhenParentsNegativThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> selector.select(solutions, -1));
    }

    @Test
    void selectWhenParentsZeroReturnsEmptyList() {
        var result = selector.select(solutions, 0);
        assertTrue(result.isEmpty());
    }

    @Test
    void selectChooseRandomSolutionsReturnsFilledList() {

    }


}
