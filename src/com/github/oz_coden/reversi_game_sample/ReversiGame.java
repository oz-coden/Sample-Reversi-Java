package com.github.oz_coden.reversi_game_sample;

import javax.swing.*;
import java.awt.*;

public class ReversiGame extends JFrame {
    private Board board;
    private CellType currentPlayer;

    private JLabel turnLabel;
    private JLabel scoreLabel;
    private CellPanel[][] cells;

    public ReversiGame() {
        setTitle("Reversi Game With Java");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        board = new Board();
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
        board.init();
        currentPlayer = CellType.BLACK;
        updateUIState();
    }

    private void handleClick(int row, int col) {
        if (!board.canPlace(row, col, currentPlayer)) return;

        board.placeAndFlip(row, col, currentPlayer);
        currentPlayer = currentPlayer.getOpponent();
        updateUIState();

        checkTurnSkipOrEnd();
    }

    private void checkTurnSkipOrEnd() {
        if (!board.hasValidMove(currentPlayer)) {
            CellType opponent = currentPlayer.getOpponent();
            if (!board.hasValidMove(opponent)) {
                endGame();
            } else {
                String playerStr = (currentPlayer == CellType.BLACK) ? "Black" : "White";
                JOptionPane.showMessageDialog(this, playerStr + " has nowhere to place the piece, so they pass.");
                currentPlayer = opponent;
                updateUIState();
            }
        }
    }

    private void updateUIState() {
        int blackCount = board.count(CellType.BLACK);
        int whiteCount = board.count(CellType.WHITE);

        for (int i = 0; i < Board.BOARD_SIZE; i++) {
            for (int j = 0; j < Board.BOARD_SIZE; j++) {
                cells[i][j].setState(board.getCell(i, j));
                boolean highlight = (board.getCell(i, j) == CellType.EMPTY && board.canPlace(i, j, currentPlayer));
                cells[i][j].setHighlight(highlight, currentPlayer);
            }
        }

        turnLabel.setText("Current Turn: " + (currentPlayer == CellType.BLACK ? "⚫ Black" : "⚪ White"));
        scoreLabel.setText("⚫ Black: " + blackCount + "   ⚪ White: " + whiteCount);
    }

    private void endGame() {
        int blackCount = board.count(CellType.BLACK);
        int whiteCount = board.count(CellType.WHITE);

        String message = "Finished!\nBlack: " + blackCount + "  White: " + whiteCount + "\n";
        if (blackCount > whiteCount) message += "Black Wins!";
        else if (whiteCount > blackCount) message += "White Wins!";
        else message += "Draw!";

        JOptionPane.showMessageDialog(this, message);
        startGame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ReversiGame().setVisible(true);
        });
    }
}