package io.github.ryleighshikhanova.hamming;

import java.util.Objects;

/**
 * Represents one unique pair of codes to compare.
 */
public record CodePair(String first, String second) {

    public CodePair {
        Objects.requireNonNull(first, "first code must not be null");
        Objects.requireNonNull(second, "second code must not be null");
    }
}
