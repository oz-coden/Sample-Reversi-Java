package com.github.oz_coden.reversi_game_sample;

public class Board {
    public static final int BOARD_SIZE = 8;
    private final CellType[][] gameGrid = new CellType[BOARD_SIZE][BOARD_SIZE];

    private final int[][] DIRS = {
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

    public boolean canPlace(int x, int y, CellType cell) {
        if (gameGrid[x][y] != CellType.EMPTY) { return false; }

        CellType opponent = cell.getOpponent();

        for (int[] dir : DIRS) {
            int rx = x + dir[0];
            int ry = y + dir[1];
            boolean hasOpponentBetween = false;

            while (rx >= 0 && rx < BOARD_SIZE && ry >= 0 && ry < BOARD_SIZE) {
                if (gameGrid[rx][ry] == opponent) {
                    hasOpponentBetween = true;
                } else if (gameGrid[rx][ry] == cell) {
                    if (hasOpponentBetween) return true;
                    else break;
                } else {
                    break;
                }
                rx += dir[0];
                ry += dir[1];
            }
        }
        return false;
    }

    public void placeAndFlip(int x, int y, CellType cell) {
        gameGrid[x][y] = cell;
        CellType opponent = cell.getOpponent();

        for (int[] dir : DIRS) {
            int rx = x + dir[0];
            int ry = y + dir[1];
            boolean hasOpponentBetween = false;

            while (rx >= 0 && rx < BOARD_SIZE && ry >= 0 && ry < BOARD_SIZE) {
                if (gameGrid[rx][ry] == opponent) {
                    hasOpponentBetween = true;
                } else if (gameGrid[rx][ry] == cell) {
                    if (hasOpponentBetween) {
                        int flipR = x + dir[0];
                        int flipC = y + dir[1];
                        while (flipR != rx || flipC != ry) {
                            gameGrid[flipR][flipC] = cell;
                            flipR += dir[0];
                            flipC += dir[1];
                        }
                    }
                    break;
                } else {
                    break;
                }

                rx += dir[0];
                ry += dir[1];
            }
        }
    }

    public boolean hasValidMove(CellType player) {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (canPlace(i, j, player)) { return true; }
            }
        }
        return false;
    }
}