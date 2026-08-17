package io.github.ryleighshikhanova.hamming;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Generates every unordered pair from a collection of codes exactly once.
 */
public final class CombinationGenerator {

    private CombinationGenerator() {
        // Utility class.
    }

    /**
     * Returns all unique two-code combinations in input order.
     *
     * @param codes codes to pair
     * @return unique unordered pairs
     * @throws IllegalArgumentException if fewer than two codes are supplied
     */
    public static List<CodePair> uniquePairs(List<String> codes) {
        Objects.requireNonNull(codes, "codes must not be null");

        if (codes.size() < 2) {
            throw new IllegalArgumentException("At least two codes are required.");
        }

        int pairCount = codes.size() * (codes.size() - 1) / 2;
        List<CodePair> pairs = new ArrayList<>(pairCount);

        for (int i = 0; i < codes.size(); i++) {
            for (int j = i + 1; j < codes.size(); j++) {
                pairs.add(new CodePair(codes.get(i), codes.get(j)));
            }
        }

        return List.copyOf(pairs);
    }
}
