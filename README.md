# Hamming Distance Analyzer

A small Java command-line application that generates every unique pair from a set of codes and calculates the Hamming distance between each pair.

The project began as a BlueJ exercise and has been refactored into a conventional Maven project with separated application logic, descriptive class names, immutable data records, and unit tests.

## Features

- Generates each unordered pair exactly once.
- Produces a positional difference mask for each pair.
- Calculates the Hamming distance from that mask.
- Accepts codes as command-line arguments or through an interactive prompt.
- Preserves the original behavior for unequal-length inputs by treating the shorter code as though it has trailing zeroes.
- Includes JUnit 5 tests for pair generation and distance calculation.
- Includes a GitHub Actions workflow that runs the Maven test suite on pushes and pull requests.

## Example

```text
$ java -jar target/hamming-distance-analyzer-1.0.0.jar 1010 1111 0011 0000
1010  1111 -> mask: 0101 | distance: 2
1010  0011 -> mask: 1001 | distance: 2
1010  0000 -> mask: 1010 | distance: 2
1111  0011 -> mask: 1100 | distance: 2
1111  0000 -> mask: 1111 | distance: 4
0011  0000 -> mask: 0011 | distance: 2
```

If no command-line arguments are provided, the application prompts for space-separated codes instead.

## Requirements

- Java 17 or newer
- Apache Maven 3.8 or newer

## Build and Test

```bash
mvn clean test
```

Package the application as an executable JAR:

```bash
mvn clean package
```

## Run

Pass codes directly:

```bash
java -jar target/hamming-distance-analyzer-1.0.0.jar 1010 1111 0011 0000
```

Or start the program without arguments and enter the codes when prompted:

```bash
java -jar target/hamming-distance-analyzer-1.0.0.jar
```

## Project Structure

```text
hamming-distance-analyzer/
├── pom.xml
├── README.md
├── .gitignore
├── .github/workflows/ci.yml
└── src/
    ├── main/java/io/github/ryleighshikhanova/hamming/
    │   ├── CodePair.java
    │   ├── CombinationGenerator.java
    │   ├── ComparisonResult.java
    │   ├── HammingDistanceApp.java
    │   └── HammingDistanceCalculator.java
    └── test/java/io/github/ryleighshikhanova/hamming/
        ├── CombinationGeneratorTest.java
        └── HammingDistanceCalculatorTest.java
```

## Design Notes

The original BlueJ version wrote generated pairs to `fields.txt` and then read the file back to perform comparisons. The refactored version keeps those pairs in memory, eliminating temporary-file ordering issues and separating pair generation from Hamming-distance calculation.
