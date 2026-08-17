package io.github.ryleighshikhanova.hamming;

import java.util.Objects;

/**
 * Contains the positional difference mask and Hamming distance for two codes.
 */
public record ComparisonResult(String differenceMask, int distance) {

    public ComparisonResult {
        Objects.requireNonNull(differenceMask, "difference mask must not be null");

        if (distance < 0) {
            throw new IllegalArgumentException("distance must not be negative");
        }
    }
}
