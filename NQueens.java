
public class NQueens {

    static int N = 30;

    static char[][] board = new char[N][N];

    // Initialize board
    static void initialize() {

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                board[i][j] = '.';
            }
        }
    }

    // Check whether position is safe
    static boolean isSafe(int row, int col) {

        // Check upper column
        for (int i = 0; i < row; i++) {

            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // Check upper left diagonal
        int i = row - 1;
        int j = col - 1;

        while (i >= 0 && j >= 0) {

            if (board[i][j] == 'Q') {
                return false;
            }

            i--;
            j--;
        }

        // Check upper right diagonal
        i = row - 1;
        j = col + 1;

        while (i >= 0 && j < N) {

            if (board[i][j] == 'Q') {
                return false;
            }

            i--;
            j++;
        }

        return true;
    }

    // Solve using backtracking
    static boolean solve(int row) {

        // All Queens are placed
        if (row == N) {
            return true;
        }

        // Try every column
        for (int col = 0; col < N; col++) {

            if (isSafe(row, col)) {

                // Place Queen
                board[row][col] = 'Q';

                // Move to next row
                if (solve(row + 1)) {
                    return true;
                }

                // Backtrack
                board[row][col] = '.';
            }
        }

        return false;
    }

    public static void main(String[] args) {

        initialize();

        if (solve(0)) {

            System.out.println("N-Queens Solution:");

            for (int i = 0; i < N; i++) {

                for (int j = 0; j < N; j++) {

                    System.out.print(board[i][j] + " ");
                }

                System.out.println();
            }

        } else {

            System.out.println("Solution not possible");
        }
    }
}
