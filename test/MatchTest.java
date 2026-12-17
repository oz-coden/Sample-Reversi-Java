package com.github.oz_coden.reversi_game_sample;

import java.util.ArrayList;
import java.util.Random;

public final class MatchTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        Match match = new Match();
        check(match.currentPlayer() == CellType.BLACK, "Black opens");
        check(match.count(CellType.BLACK) == 2 && match.count(CellType.WHITE) == 2, "initial counts");
        check(match.play(-1, 0) == Match.TurnResult.ILLEGAL, "out of bounds rejected");
        check(match.play(3, 3) == Match.TurnResult.ILLEGAL, "occupied square rejected");
        check(match.play(0, 0) == Match.TurnResult.ILLEGAL, "non-capture rejected");
        check(match.play(2, 3) == Match.TurnResult.NEXT, "legal move");
        check(match.cellAt(3, 3) == CellType.BLACK, "captured disc flipped");
        check(match.count(CellType.BLACK) == 4 && match.count(CellType.WHITE) == 1, "move counts");

        // Black's second move captures to the left and diagonally down-left.
        check(match.play(2, 4) == Match.TurnResult.NEXT, "white sets up a two-direction capture");
        check(match.cellAt(2, 4) == CellType.WHITE && match.cellAt(3, 4) == CellType.WHITE,
                "both capture targets are white before the move");
        check(match.play(2, 5) == Match.TurnResult.NEXT, "two-direction move is legal");
        check(match.cellAt(2, 4) == CellType.BLACK, "horizontal capture flipped");
        check(match.cellAt(3, 4) == CellType.BLACK, "diagonal capture flipped");
        check(match.cellAt(4, 4) == CellType.WHITE, "uncaptured white disc stays white");

        int passes = 0;
        for (int seed = 0; seed < 32; seed++) {
            match.reset();
            var random = new Random(seed);
            int occupied = 4;
            while (!match.isFinished()) {
                var legal = new ArrayList<Integer>();
                for (int r = 0; r < 8; r++) {
                    for (int c = 0; c < 8; c++) {
                        if (match.canPlay(r, c)) legal.add(8 * r + c);
                    }
                }
                check(!legal.isEmpty(), "turn must have a legal move");
                CellType before = match.currentPlayer();
                int square = legal.get(random.nextInt(legal.size()));
                Match.TurnResult result = match.play(square / 8, square % 8);
                check(result != Match.TurnResult.ILLEGAL, "listed move must succeed");
                check(match.count(CellType.BLACK) + match.count(CellType.WHITE) == ++occupied,
                        "only one new disc per turn");
                if (result == Match.TurnResult.PASS) {
                    passes++;
                    check(match.currentPlayer() == before, "pass retains player");
                } else if (result == Match.TurnResult.NEXT) {
                    check(match.currentPlayer() == before.getOpponent(), "normal turn swaps player");
                }
            }
            check(match.play(0, 0) == Match.TurnResult.ILLEGAL, "finished match rejects moves");
        }
        check(passes > 0, "fixed seeds exercise pass");
        match.reset();
        check(!match.isFinished() && match.currentPlayer() == CellType.BLACK && match.canPlay(2, 3),
                "reset after completion");
        System.out.println("MatchTest passed (32 games, " + passes + " automatic passes)");
    }
}
