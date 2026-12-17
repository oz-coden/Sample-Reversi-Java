package com.github.oz_coden.reversi_game_sample;

/** A local two-player match; owns turn resolution independently of the UI. */
final class Match {
    enum TurnResult { ILLEGAL, NEXT, PASS, FINISHED }

    private final Board board = new Board();
    private CellType currentPlayer = CellType.BLACK;
    private boolean finished;

    CellType currentPlayer() { return currentPlayer; }
    boolean isFinished() { return finished; }
    CellType cellAt(int row, int col) { return board.getCell(row, col); }
    int count(CellType cell) { return board.count(cell); }

    boolean canPlay(int row, int col) {
        return !finished && board.canPlace(row, col, currentPlayer);
    }

    TurnResult play(int row, int col) {
        if (!canPlay(row, col)) return TurnResult.ILLEGAL;
        board.placeAndFlip(row, col, currentPlayer);
        CellType opponent = currentPlayer.getOpponent();
        if (board.hasValidMove(opponent)) {
            currentPlayer = opponent;
            return TurnResult.NEXT;
        }
        if (board.hasValidMove(currentPlayer)) return TurnResult.PASS;
        finished = true;
        return TurnResult.FINISHED;
    }

    void reset() {
        board.init();
        currentPlayer = CellType.BLACK;
        finished = false;
    }
}
