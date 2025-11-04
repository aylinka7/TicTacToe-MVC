public class Model {
    public static final int SIZE = 3;
    private int white; // компьютер O
    private int black; // игрок X

    private final static int[] moves = {4, 0, 2, 6, 8, 1, 3, 5, 7};
    private static boolean[] won = new boolean[1 << 9];
    private static final int DONE = (1 << 9) - 1;

    static {
        isWon((1 << 0) | (1 << 1) | (1 << 2));
        isWon((1 << 3) | (1 << 4) | (1 << 5));
        isWon((1 << 6) | (1 << 7) | (1 << 8));
        isWon((1 << 0) | (1 << 3) | (1 << 6));
        isWon((1 << 1) | (1 << 4) | (1 << 7));
        isWon((1 << 2) | (1 << 5) | (1 << 8));
        isWon((1 << 0) | (1 << 4) | (1 << 8));
        isWon((1 << 2) | (1 << 4) | (1 << 6));
    }

    private static void isWon(int pos) {
        for (int i = 0; i < DONE; i++) {
            if ((i & pos) == pos) won[i] = true;
        }
    }

    public boolean playerMove(int index) {
        if (index < 0 || index > 8) return false;
        if (((white | black) & (1 << index)) != 0) return false;
        black |= 1 << index;
        return true;
    }

    public boolean computerMove() {
        if ((white | black) == DONE) return false;
        int best = bestMove();
        white |= 1 << best;
        return true;
    }

    private int bestMove() {
        int bestmove = -1;
        loop:
        for (int i = 0; i < 9; i++) {
            int mw = moves[i];
            if (((white & (1 << mw)) == 0) && ((black & (1 << mw)) == 0)) {
                int pw = white | (1 << mw);
                if (won[pw]) return mw; // выигрыш компьютера
                for (int mb = 0; mb < 9; mb++) {
                    if (((pw & (1 << mb)) == 0) && ((black & (1 << mb)) == 0)) {
                        int pb = black | (1 << mb);
                        if (won[pb]) continue loop; // блокируем игрока
                    }
                }
                if (bestmove == -1) bestmove = mw;
            }
        }
        if (bestmove != -1) return bestmove;
        for (int i = 0; i < 9; i++) {
            int mw = moves[i];
            if (((white & (1 << mw)) == 0) && ((black & (1 << mw)) == 0)) return mw;
        }
        return -1;
    }

    public int getCell(int row, int col) {
        int idx = row * SIZE + col;
        if ((black & (1 << idx)) != 0) return 1; // X
        if ((white & (1 << idx)) != 0) return 2; // O
        return 0;
    }

    public int checkWinner() {
        if (won[white]) return 2; // компьютер
        if (won[black]) return 1; // игрок
        if ((white | black) == DONE) return 3; // ничья
        return 0;
    }

    public void reset() {
        white = black = 0;
    }
}
