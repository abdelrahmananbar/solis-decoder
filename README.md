# Solis Decoder

A Java implementation of the classic digit-string decoding problem: count and enumerate the ways a sequence of digits can map to letters when `1` through `26` represent `a` through `z`.

This project was originally developed for the CSEN 703 Analysis of Algorithms course. It contains multiple algorithmic approaches to the same decoding task, allowing their behavior and trade-offs to be compared.

## Decoding Rules

The mapping is:

```text
1 -> a, 2 -> b, ..., 26 -> z
```

An encoded string can be split into one- or two-digit numbers, as long as each number is between `1` and `26`. Each valid split represents one decoded sequence.

For example, `111` has three decodings:

```text
1 | 1 | 1  -> aaa
11 | 1     -> ka
1 | 11     -> ak
```

The digit `0` cannot be decoded alone. It can only occur as part of a valid two-digit number, such as `10` or `20`. Any zero not paired with a preceding `1` or `2` makes that decoding path invalid.

## Algorithms and Methods

The implementation is in `csen703.main.assignment1.TheSolisCode`.

### What does DP mean?

**DP** stands for **dynamic programming**. It is a technique for solving a problem by breaking it into smaller, overlapping subproblems and saving each subproblem's answer so it does not need to be recalculated.

For decoding, let `ways(i)` be the number of ways to decode the part of the input starting at position `i`. The answer at a position can come from:

1. Decoding one valid digit, then using the answer at `i + 1`.
2. Decoding two valid digits (a number from `10` to `26`), then using the answer at `i + 2`.

The base case is that there is one way to decode an empty suffix: choose no more letters. If neither a valid one-digit nor a valid two-digit choice can be made, that position has zero decodings.

### Recursive divide-and-conquer: `SolisDecodeDiv(String code)`

This method solves the problem by recursively trying valid one-digit and two-digit choices and adding the counts for the remaining suffixes. It is the divide-and-conquer/recursive version: it does not store earlier answers, so the same suffix can be solved repeatedly.

- Straightforward expression of the recurrence
- Recomputes overlapping suffixes
- Exponential worst-case time for long inputs

### Dynamic-programming count: `SolisDecodeDP(String code)`

This computes the same count as the recursive version, but fills an array from the end of the string toward the beginning. Each array entry stores the number of ways to decode the suffix at that position. The next one or two entries are reused instead of recalculating the suffix recursively.

- Reuses previously computed subproblem results
- Linear time in the input length
- Linear auxiliary space

### Dynamic-programming enumeration: `SolisDecodedResults(String code)`

This also uses dynamic programming, but instead of storing a count at each position, it stores the partial decoded strings. A valid single digit extends the strings from one position earlier; a valid two-digit number extends the strings from two positions earlier.

Unlike the count-only DP method, it must construct and return every decoding. The number of results can grow exponentially with input length, so runtime and memory depend on the total output size.

### `ConvertNumbersToText(int number)`

Converts a valid number from `1` through `26` to its corresponding lowercase letter.

## Project Layout

```text
solis-decoder/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/java/csen703/main/assignment1/
    │   └── TheSolisCode.java
    └── test/java/csen703/test/assignment1/
        ├── TheSolisTest.java
        ├── TheSolisExtendedTest.java
        └── Solis2.java
```

Eclipse workspace metadata and compiled `.class` files are intentionally excluded. Maven and JUnit 5 are configured for a portable build.

## Requirements

- JDK 17 or newer
- Apache Maven 3.6 or newer

Check the installed tools:

```bash
java -version
mvn -version
```

## Build and Tests

Run the project tests:

```bash
mvn clean test
```

Package the compiled project:

```bash
mvn clean package
```

## Run the Example

The existing `main` method demonstrates the recursive counter with the input `111`.

```bash
mvn -q compile exec:java -Dexec.mainClass=csen703.main.assignment1.TheSolisCode
```

The class's main method currently prints the count returned by `SolisDecodeDiv`.

## Call the Methods

```java
import csen703.main.assignment1.TheSolisCode;

String encoded = "111";

int recursiveCount = TheSolisCode.SolisDecodeDiv(encoded);
int dynamicCount = TheSolisCode.SolisDecodeDP(encoded);
var decodedStrings = TheSolisCode.SolisDecodedResults(encoded);
```

For `111`, the expected count is `3`, and the decoded strings are `aaa`, `ka`, and `ak` (the enumeration order is determined by the implementation).

## Input and Limitations

- Inputs are expected to contain decimal digits only.
- The counting methods return `Integer`; sufficiently long inputs may exceed the integer range.
- The recursive implementation may be impractical for long strings due to repeated work and recursion depth.
- Listing every decoding may require exponential time and memory because the output itself can be exponential in size.
- The source methods do not share one input-validation policy; callers should supply non-null digit strings.

## Tests

`TheSolisTest` contains JUnit Jupiter tests for the decoding methods, including regular inputs, zero-containing inputs, longer strings, and decoded-result behavior. The placeholder test classes are retained from the original project structure.
