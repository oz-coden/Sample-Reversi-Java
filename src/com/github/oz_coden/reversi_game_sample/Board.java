package com.github.oz_coden.reversi_game_sample;

public final class Board {
    public static final int BOARD_SIZE = 8;
    private final CellType[][] gameGrid = new CellType[BOARD_SIZE][BOARD_SIZE];

    private static final int[][] DIRS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
    };

    public Board() {
        init();
    }

    public void init() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                gameGrid[i][j] = CellType.EMPTY;
            }
        }

        gameGrid[3][3] = CellType.WHITE;
        gameGrid[3][4] = CellType.BLACK;
        gameGrid[4][3] = CellType.BLACK;
        gameGrid[4][4] = CellType.WHITE;
    }

    public CellType getCell(int x, int y) {
        return gameGrid[x][y];
    }

    public int count(CellType state) {
        int count = 0;
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (gameGrid[i][j] == state) { count++; }
            }
        }
        return count;
    }

    public boolean canPlace(int row, int col, CellType player) {
        return !captures(row, col, player).isEmpty();
    }

    public void placeAndFlip(int row, int col, CellType player) {
        var flips = captures(row, col, player);
        if (flips.isEmpty()) {
            throw new IllegalArgumentException("Illegal move");
        }
        gameGrid[row][col] = player;
        for (Square square : flips) {
            gameGrid[square.row()][square.col()] = player;
        }
    }

    public boolean hasValidMove(CellType player) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (canPlace(row, col, player)) return true;
            }
        }
        return false;
    }

    private java.util.List<Square> captures(int row, int col, CellType player) {
        if ((player != CellType.BLACK && player != CellType.WHITE)
                || !inside(row, col) || gameGrid[row][col] != CellType.EMPTY) {
            return java.util.List.of();
        }

        var flips = new java.util.ArrayList<Square>();
        for (int[] direction : DIRS) {
            int dr = direction[0];
            int dc = direction[1];
            int r = row + dr;
            int c = col + dc;
            while (inside(r, c) && gameGrid[r][c] == player.getOpponent()) {
                r += dr;
                c += dc;
            }
            if (inside(r, c) && gameGrid[r][c] == player) {
                for (int fr = row + dr, fc = col + dc; fr != r || fc != c; fr += dr, fc += dc) {
                    flips.add(new Square(fr, fc));
                }
            }
        }
        return flips;
    }

    private static boolean inside(int row, int col) {
        return row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE;
    }

    private record Square(int row, int col) {}
}
