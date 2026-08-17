package io.github.ryleighshikhanova.hamming;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HammingDistanceCalculatorTest {

    @Test
    void returnsZeroDistanceForIdenticalCodes() {
        ComparisonResult result = HammingDistanceCalculator.compare("1010", "1010");

        assertEquals("0000", result.differenceMask());
        assertEquals(0, result.distance());
    }

    @Test
    void calculatesDifferenceMaskAndDistance() {
        ComparisonResult result = HammingDistanceCalculator.compare("1010", "1111");

        assertEquals("0101", result.differenceMask());
        assertEquals(2, result.distance());
    }

    @Test
    void padsShorterCodeWithTrailingZeroes() {
        ComparisonResult result = HammingDistanceCalculator.compare("101", "10");

        assertEquals("001", result.differenceMask());
        assertEquals(1, result.distance());
    }
}
