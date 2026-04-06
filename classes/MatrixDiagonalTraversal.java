/**
 * MatrixDiagonalTraversal demonstrates how to traverse the left (primary)
 * and right (secondary) diagonals of a square matrix, as well as all
 * diagonals of a rectangular matrix.
 *
 * Left diagonal  : top-left to bottom-right (row == col)
 * Right diagonal : top-right to bottom-left (row + col == n - 1)
 */
public class MatrixDiagonalTraversal {

    /**
     * Prints the left (primary) diagonal of a square matrix.
     * These are elements where row index equals column index.
     *
     * @param matrix a 2D integer array (square matrix)
     */
    public static void printLeftDiagonal(int[][] matrix) {
        int n = matrix.length;
        System.out.print("Left Diagonal:  ");
        for (int i = 0; i < n; i++) {
            System.out.print(matrix[i][i]);
            if (i < n - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    /**
     * Prints the right (secondary) diagonal of a square matrix.
     * These are elements where row + col == n - 1.
     *
     * @param matrix a 2D integer array (square matrix)
     */
    public static void printRightDiagonal(int[][] matrix) {
        int n = matrix.length;
        System.out.print("Right Diagonal: ");
        for (int i = 0; i < n; i++) {
            System.out.print(matrix[i][n - 1 - i]);
            if (i < n - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    /**
     * Returns the sum of the left diagonal elements.
     *
     * @param matrix a 2D integer array (square matrix)
     * @return sum of left diagonal elements
     */
    public static int leftDiagonalSum(int[][] matrix) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];
        }
        return sum;
    }

    /**
     * Returns the sum of the right diagonal elements.
     *
     * @param matrix a 2D integer array (square matrix)
     * @return sum of right diagonal elements
     */
    public static int rightDiagonalSum(int[][] matrix) {
        int sum = 0;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            sum += matrix[i][n - 1 - i];
        }
        return sum;
    }

    /**
     * Prints all top-left-to-bottom-right diagonals of a rectangular matrix.
     * Works for both square and non-square matrices.
     *
     * @param matrix a 2D integer array
     */
    public static void printAllLeftDiagonals(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        System.out.println("All Left Diagonals (top-left to bottom-right):");
        // Diagonals starting from the first row
        for (int col = 0; col < cols; col++) {
            System.out.print("  ");
            int r = 0, c = col;
            while (r < rows && c < cols) {
                if (c > col) {
                    System.out.print(", ");
                }
                System.out.print(matrix[r][c]);
                r++;
                c++;
            }
            System.out.println();
        }
        // Diagonals starting from the first column (skip row 0, already covered)
        for (int row = 1; row < rows; row++) {
            System.out.print("  ");
            int r = row, c = 0;
            while (r < rows && c < cols) {
                if (r > row) {
                    System.out.print(", ");
                }
                System.out.print(matrix[r][c]);
                r++;
                c++;
            }
            System.out.println();
        }
    }

    /**
     * Prints all top-right-to-bottom-left diagonals of a rectangular matrix.
     * Works for both square and non-square matrices.
     *
     * @param matrix a 2D integer array
     */
    public static void printAllRightDiagonals(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        System.out.println("All Right Diagonals (top-right to bottom-left):");
        // Diagonals starting from the first row
        for (int col = cols - 1; col >= 0; col--) {
            System.out.print("  ");
            int r = 0, c = col;
            while (r < rows && c >= 0) {
                if (c < col) {
                    System.out.print(", ");
                }
                System.out.print(matrix[r][c]);
                r++;
                c--;
            }
            System.out.println();
        }
        // Diagonals starting from the last column (skip row 0, already covered)
        for (int row = 1; row < rows; row++) {
            System.out.print("  ");
            int r = row, c = cols - 1;
            while (r < rows && c >= 0) {
                if (r > row) {
                    System.out.print(", ");
                }
                System.out.print(matrix[r][c]);
                r++;
                c--;
            }
            System.out.println();
        }
    }

    /**
     * Pretty-prints a matrix to the console.
     *
     * @param matrix a 2D integer array
     */
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int j = 0; j < row.length; j++) {
                System.out.printf("%4d", row[j]);
            }
            System.out.println();
        }
    }

    // ---- Demo ----
    public static void main(String[] args) {
        // 4x4 square matrix
        int[][] square = {
            { 1,  2,  3,  4},
            { 5,  6,  7,  8},
            { 9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        System.out.println("=== Square Matrix (4x4) ===");
        printMatrix(square);
        System.out.println();

        printLeftDiagonal(square);
        printRightDiagonal(square);
        System.out.println("Left Diagonal Sum:  " + leftDiagonalSum(square));
        System.out.println("Right Diagonal Sum: " + rightDiagonalSum(square));
        System.out.println();

        printAllLeftDiagonals(square);
        System.out.println();
        printAllRightDiagonals(square);

        // 3x5 rectangular matrix
        int[][] rect = {
            { 1,  2,  3,  4,  5},
            { 6,  7,  8,  9, 10},
            {11, 12, 13, 14, 15}
        };

        System.out.println("\n=== Rectangular Matrix (3x5) ===");
        printMatrix(rect);
        System.out.println();

        printAllLeftDiagonals(rect);
        System.out.println();
        printAllRightDiagonals(rect);
    }
}
