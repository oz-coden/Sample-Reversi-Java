package com.github.oz_coden.reversi_game_sample;

import javax.swing.*;
import java.awt.*;

public class ReversiGame extends JFrame {
    private final Match match = new Match();

    private final JLabel turnLabel;
    private final JLabel scoreLabel;
    private final CellPanel[][] cells;

    public ReversiGame() {
        setTitle("Reversi Game With Java");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        cells = new CellPanel[Board.BOARD_SIZE][Board.BOARD_SIZE];

        JPanel statusPanel = new JPanel(new GridLayout(1, 2));
        statusPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        turnLabel = new JLabel();
        turnLabel.setFont(new Font("SansSerif", Font.BOLD, 18));

        scoreLabel = new JLabel();
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        scoreLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        statusPanel.add(turnLabel);
        statusPanel.add(scoreLabel);
        add(statusPanel, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel(new GridLayout(Board.BOARD_SIZE, Board.BOARD_SIZE));
        boardPanel.setPreferredSize(new Dimension(500, 500));
        boardPanel.setBackground(Color.BLACK);

        for (int i = 0; i < Board.BOARD_SIZE; i++) {
            for (int j = 0; j < Board.BOARD_SIZE; j++) {
                cells[i][j] = new CellPanel(i, j, this::handleClick);
                boardPanel.add(cells[i][j]);
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        startGame();

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void startGame() {
        match.reset();
        updateUIState();
    }

    private void handleClick(int row, int col) {
        Match.TurnResult result = match.play(row, col);
        if (result == Match.TurnResult.ILLEGAL) return;

        updateUIState();
        if (result == Match.TurnResult.FINISHED) {
            endGame();
        } else if (result == Match.TurnResult.PASS) {
            String passed = match.currentPlayer() == CellType.BLACK ? "White" : "Black";
            JOptionPane.showMessageDialog(this, passed + " has nowhere to place the piece, so they pass.");
        }
    }

    private void updateUIState() {
        CellType currentPlayer = match.currentPlayer();
        int blackCount = match.count(CellType.BLACK);
        int whiteCount = match.count(CellType.WHITE);

        for (int i = 0; i < Board.BOARD_SIZE; i++) {
            for (int j = 0; j < Board.BOARD_SIZE; j++) {
                cells[i][j].setState(match.cellAt(i, j));
                boolean highlight = (match.canPlay(i, j));
                cells[i][j].setHighlight(highlight, currentPlayer);
            }
        }

        turnLabel.setText(match.isFinished() ? "Finished!" : "Current Turn: " + (currentPlayer == CellType.BLACK ? "⚫ Black" : "⚪ White"));
        scoreLabel.setText("⚫ Black: " + blackCount + "   ⚪ White: " + whiteCount);
    }

    private void endGame() {
        int blackCount = match.count(CellType.BLACK);
        int whiteCount = match.count(CellType.WHITE);

        String message = "Finished!\nBlack: " + blackCount + "  White: " + whiteCount + "\n";
        if (blackCount > whiteCount) message += "Black Wins!";
        else if (whiteCount > blackCount) message += "White Wins!";
        else message += "Draw!";

        JOptionPane.showMessageDialog(this, message);
        startGame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ReversiGame().setVisible(true));
    }
}
