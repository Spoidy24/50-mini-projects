import java.util.*;

/** Tic-Tac-Toe: two-player or vs an unbeatable minimax AI. Cells are 1-9. */
public class TicTacToe {
    private final char[] board = {'1','2','3','4','5','6','7','8','9'};

    void print() {
        System.out.println();
        for (int r = 0; r < 3; r++) {
            System.out.printf(" %c | %c | %c%n", board[r*3], board[r*3+1], board[r*3+2]);
            if (r < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }
    boolean place(int cell, char p) {
        if (cell < 1 || cell > 9 || board[cell-1] == 'X' || board[cell-1] == 'O') return false;
        board[cell-1] = p; return true;
    }
    char winner() {
        int[][] lines = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
        for (int[] l : lines) if (board[l[0]] == board[l[1]] && board[l[1]] == board[l[2]]) return board[l[0]];
        for (char c : board) if (c != 'X' && c != 'O') return 0; // still playing
        return 'D'; // draw
    }
    int minimax(boolean maximising) {
        char w = winner();
        if (w == 'O') return 10; if (w == 'X') return -10; if (w == 'D') return 0;
        int best = maximising ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        for (int i = 0; i < 9; i++) if (board[i] != 'X' && board[i] != 'O') {
            char saved = board[i]; board[i] = maximising ? 'O' : 'X';
            int score = minimax(!maximising); board[i] = saved;
            best = maximising ? Math.max(best, score) : Math.min(best, score);
        }
        return best;
    }
    int bestMove() {
        int best = Integer.MIN_VALUE, move = -1;
        for (int i = 0; i < 9; i++) if (board[i] != 'X' && board[i] != 'O') {
            char saved = board[i]; board[i] = 'O';
            int score = minimax(false); board[i] = saved;
            if (score > best) { best = score; move = i; }
        }
        return move + 1;
    }
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Tic-Tac-Toe Demo: X plays 1,9,3 vs AI (O) ===");
            for (int xMove : new int[]{1, 9, 3, 7, 8}) {
                if (game.winner() != 0) break;
                if (!game.place(xMove, 'X')) continue;
                System.out.println("X -> " + xMove); game.print();
                if (game.winner() != 0) break;
                int o = game.bestMove(); game.place(o, 'O');
                System.out.println("AI O -> " + o); game.print();
            }
            char w = game.winner(); System.out.println(w == 'D' ? "Draw!" : "Winner: " + w); return;
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Play vs AI? (y/n): ");
        boolean vsAi = sc.hasNextLine() && sc.nextLine().trim().equalsIgnoreCase("y");
        char turn = 'X';
        while (game.winner() == 0) {
            game.print();
            if (vsAi && turn == 'O') {
                int m = game.bestMove(); game.place(m, 'O'); System.out.println("AI plays " + m);
            } else {
                System.out.print("Player " + turn + ", cell (1-9): ");
                if (!sc.hasNextLine()) return;
                try { if (!game.place(Integer.parseInt(sc.nextLine().trim()), turn)) { System.out.println("Cell taken/invalid."); continue; } }
                catch (Exception e) { System.out.println("Enter 1-9."); continue; }
            }
            turn = turn == 'X' ? 'O' : 'X';
        }
        game.print();
        char w = game.winner(); System.out.println(w == 'D' ? "It's a draw!" : "Player " + w + " wins!");
    }
}
