package com.github.oz_coden.reversi_game_sample;

public enum CellType {
    EMPTY,
    BLACK,
    WHITE;

    public CellType getOpponent() {
        if (this == BLACK) { return WHITE; }
        if (this == WHITE) { return BLACK; }
        return EMPTY;
    }
}