public class TicTacToeWithComputer {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };
        java.util.Random rand = new java.util.Random();

        boolean playerTurn = true; // player 'X' starts
        while (true) {
            printBoard(board);
            if (playerTurn) {
                System.out.println("Player's turn");
                int r = -1, c = -1;
                while (true) {
                    System.out.print("Enter a row (0,1 or 2): ");
                    if (!sc.hasNextInt()) { sc.next(); continue; }
                    r = sc.nextInt();
                    System.out.print("Enter a column (0,1 or 2): ");
                    if (!sc.hasNextInt()) { sc.next(); continue; }
                    c = sc.nextInt();
                    if (r < 0 || r > 2 || c < 0 || c > 2) {
                        System.out.println("Invalid position. Try again.");
                        continue;
                    }
                    if (board[r][c] != ' ') {
                        System.out.println("Cell already taken. Try again.");
                        continue;
                    }
                    break;
                }
                board[r][c] = 'X';
                if (hasWon(board, 'X')) {
                    printBoard(board);
                    System.out.println("\nGame ended, Player Win");
                    break;
                }
            } else {
                // computer move (random)
                System.out.println("Computer's turn");
                int r, c;
                int tries = 0;
                do {
                    r = rand.nextInt(3);
                    c = rand.nextInt(3);
                    tries++;
                } while (board[r][c] != ' ' && tries < 100);
                // fallback linear find if random fails
                if (board[r][c] != ' ') {
                    outer:
                    for (int i = 0; i < 3; i++)
                        for (int j = 0; j < 3; j++)
                            if (board[i][j] == ' ') { r = i; c = j; break outer; }
                }
                board[r][c] = 'O';
                if (hasWon(board, 'O')) {
                    printBoard(board);
                    System.out.println("\nGame ended, CPU Win");
                    break;
                }
            }

            if (isFull(board)) {
                printBoard(board);
                System.out.println("\nGame ended, Draw");
                break;
            }
            playerTurn = !playerTurn;
        }
    }

    static boolean hasWon(char[][] b, char p) {
        for (int i = 0; i < 3; i++)
            if (b[i][0] == p && b[i][1] == p && b[i][2] == p) return true;
        for (int j = 0; j < 3; j++)
            if (b[0][j] == p && b[1][j] == p && b[2][j] == p) return true;
        if (b[0][0] == p && b[1][1] == p && b[2][2] == p) return true;
        if (b[0][2] == p && b[1][1] == p && b[2][0] == p) return true;
        return false;
    }

    static boolean isFull(char[][] b) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (b[i][j] == ' ') return false;
        return true;
    }

    static void printBoard(char[][] b) {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + b[i][0] + " | " + b[i][1] + " | " + b[i][2]);
            if (i < 2) System.out.println("---------");
        }
        System.out.println();
    }
}