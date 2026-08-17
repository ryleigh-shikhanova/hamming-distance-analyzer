package io.github.ryleighshikhanova.hamming;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Command-line entry point for the Hamming Distance Analyzer.
 */
public final class HammingDistanceApp {

    private HammingDistanceApp() {
        // Application entry point only.
    }

    public static void main(String[] args) {
        List<String> codes = args.length > 0 ? List.of(args) : readCodesFromConsole();

        if (codes.size() < 2) {
            System.err.println("Please provide at least two codes.");
            return;
        }

        for (CodePair pair : CombinationGenerator.uniquePairs(codes)) {
            ComparisonResult result = HammingDistanceCalculator.compare(pair.first(), pair.second());

            System.out.printf(
                    "%s  %s -> mask: %s | distance: %d%n",
                    pair.first(),
                    pair.second(),
                    result.differenceMask(),
                    result.distance());
        }
    }

    private static List<String> readCodesFromConsole() {
        System.out.print("Enter codes separated by spaces: ");

        try (Scanner scanner = new Scanner(System.in)) {
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return List.of();
            }
            return Arrays.asList(input.split("\\s+"));
        }
    }
}
