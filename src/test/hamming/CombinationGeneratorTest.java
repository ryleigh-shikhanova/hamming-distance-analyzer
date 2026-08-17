package io.github.ryleighshikhanova.hamming;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class CombinationGeneratorTest {

    @Test
    void generatesEveryUniquePairOnce() {
        List<CodePair> pairs = CombinationGenerator.uniquePairs(List.of("A", "B", "C", "D"));

        assertEquals(
                List.of(
                        new CodePair("A", "B"),
                        new CodePair("A", "C"),
                        new CodePair("A", "D"),
                        new CodePair("B", "C"),
                        new CodePair("B", "D"),
                        new CodePair("C", "D")),
                pairs);
    }

    @Test
    void rejectsFewerThanTwoCodes() {
        assertThrows(
                IllegalArgumentException.class,
                () -> CombinationGenerator.uniquePairs(List.of("A")));
    }
}
