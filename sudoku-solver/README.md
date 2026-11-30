# Sudoku Solver in Java

A command-line solver that takes a partially filled 9×9 Sudoku grid and prints a completed board.

## Puzzle and solution

In the input, `0` and `.` represent empty cells.

```text
Puzzle      Solution
530070000   534678912
600195000   672195348
098000060   198342567
800060003   859761423
400803001   426853791
700020006   713924856
060000280   961537284
000419005   287419635
000080079   345286179
```

## How it works

The solver rules out digits already used in each blank cell's row, column, or 3×3 box. It tries the cell with the fewest legal choices first. If a guess leaves a cell with no legal digits, it backtracks and tries another choice.

The solver returns the first solution it finds. It reports unsolvable puzzles and rejects malformed input or conflicting clues.

## Run the example

From this folder, use a JDK to compile and run the solver. No external libraries are required.

**PowerShell**

```powershell
javac SudokuSolver.java
Get-Content example.txt | java SudokuSolver
```

**Bash or Zsh**

```sh
javac SudokuSolver.java
java SudokuSolver < example.txt
```
