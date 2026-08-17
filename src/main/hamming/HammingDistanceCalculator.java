package io.github.ryleighshikhanova.hamming;

import java.util.Objects;

/**
 * Compares codes position by position and calculates their Hamming distance.
 *
 * <p>If the codes have different lengths, the shorter code is treated as if it
 * were padded with trailing zeroes. This preserves the behavior of the original
 * implementation.</p>
 */
public final class HammingDistanceCalculator {

    private HammingDistanceCalculator() {
        // Utility class.
    }

    /**
     * Compares two codes and returns both their difference mask and distance.
     *
     * @param first first code
     * @param second second code
     * @return comparison result
     */
    public static ComparisonResult compare(String first, String second) {
        Objects.requireNonNull(first, "first code must not be null");
        Objects.requireNonNull(second, "second code must not be null");

        int length = Math.max(first.length(), second.length());
        StringBuilder differenceMask = new StringBuilder(length);
        int distance = 0;

        for (int i = 0; i < length; i++) {
            char firstCharacter = characterOrZero(first, i);
            char secondCharacter = characterOrZero(second, i);
            boolean differs = firstCharacter != secondCharacter;

            differenceMask.append(differs ? '1' : '0');
            if (differs) {
                distance++;
            }
        }

        return new ComparisonResult(differenceMask.toString(), distance);
    }

    private static char characterOrZero(String value, int index) {
        return index < value.length() ? value.charAt(index) : '0';
    }
}
