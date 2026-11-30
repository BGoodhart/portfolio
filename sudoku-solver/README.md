# Sudoku Solver in Java

This command-line solver fills in a 9×9 Sudoku grid. It reads nine rows from standard input, with a dot or zero marking each blank. It prints one completed grid, reports when no solution exists, and rejects conflicting clues or malformed input.

For each blank, the solver excludes digits already present in its row, column, or 3×3 box. It starts with the blank with the fewest remaining choices, tries a digit, and backtracks if that choice leaves any blank with no candidates. It stops at the first solution.

## Run the example

Compile with a JDK, then feed in the included puzzle. No external libraries are needed.

```sh
javac SudokuSolver.java
java SudokuSolver < example.txt
```

In PowerShell, use `Get-Content example.txt | java SudokuSolver`.

This is a standalone reference implementation written for the portfolio.
