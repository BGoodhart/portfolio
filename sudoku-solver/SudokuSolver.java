import java.util.Scanner;

public class SudokuSolver {
    private static final int SIZE = 9;
    private static final int ALL = (1 << SIZE) - 1;

    private static int candidates(int[][] grid, int row, int col) {
        int available = ALL;
        int boxRow = row / 3 * 3;
        int boxCol = col / 3 * 3;
        for (int i = 0; i < SIZE; i++) {
            available &= ~bit(grid[row][i]);
            available &= ~bit(grid[i][col]);
            available &= ~bit(grid[boxRow + i / 3][boxCol + i % 3]);
        }
        return available;
    }

    private static int bit(int value) {
        return value == 0 ? 0 : 1 << (value - 1);
    }

    private static boolean solve(int[][] grid) {
        int row = -1;
        int col = -1;
        int choices = ALL;
        boolean foundBlank = false;
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] != 0) {
                    continue;
                }
                int allowed = candidates(grid, r, c);
                if (allowed == 0) {
                    return false;
                }
                if (!foundBlank || Integer.bitCount(allowed) < Integer.bitCount(choices)) {
                    row = r;
                    col = c;
                    choices = allowed;
                    foundBlank = true;
                }
            }
        }
        if (!foundBlank) {
            return true;
        }
        for (int digit = 1; digit <= SIZE; digit++) {
            if ((choices & bit(digit)) != 0) {
                grid[row][col] = digit;
                if (solve(grid)) {
                    return true;
                }
            }
        }
        grid[row][col] = 0;
        return false;
    }

    private static int[][] readGrid(Scanner input) {
        int[][] grid = new int[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            if (!input.hasNext()) {
                throw new IllegalArgumentException("Expected nine rows.");
            }
            String line = input.next();
            if (!line.matches("[0-9.]{9}")) {
                throw new IllegalArgumentException("Each row must have nine digits or dots.");
            }
            for (int col = 0; col < SIZE; col++) {
                char ch = line.charAt(col);
                int digit = ch == '.' ? 0 : ch - '0';
                if (digit != 0 && (candidates(grid, row, col) & bit(digit)) == 0) {
                    throw new IllegalArgumentException("The given digits conflict.");
                }
                grid[row][col] = digit;
            }
        }
        if (input.hasNext()) {
            throw new IllegalArgumentException("Expected exactly nine rows.");
        }
        return grid;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int[][] grid = readGrid(input);
            if (!solve(grid)) {
                System.out.println("No solution.");
                return;
            }
            for (int[] row : grid) {
                for (int digit : row) {
                    System.out.print(digit);
                }
                System.out.println();
            }
        } catch (IllegalArgumentException error) {
            System.err.println(error.getMessage());
            System.exit(1);
        }
    }
}
