package com.github.oz_coden.reversi_game_sample;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.BiConsumer;

public class CellPanel extends JPanel {
    private CellType state = CellType.EMPTY;
    private boolean isHighlight = false;
    private CellType highlightColor = CellType.EMPTY;

    public CellPanel(int x, int y, BiConsumer<Integer, Integer> onClick) {
        setBackground(new Color(34, 139, 34));
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (onClick != null) {
                    onClick.accept(x, y);
                }
            }
        });
    }

    public void setState(CellType state) {
        this.state = state;
        repaint();
    }

    public void setHighlight(boolean isHighlight, CellType highlightColor) {
        this.isHighlight = isHighlight;
        this.highlightColor = highlightColor;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int padding = 6;

        if (state == CellType.BLACK) {
            g2.setColor(Color.BLACK);
            g2.fillOval(padding, padding, getWidth() - padding * 2, getHeight() - padding * 2);
        } else if (state == CellType.WHITE) {
            g2.setColor(Color.WHITE);
            g2.fillOval(padding, padding, getWidth() - padding * 2, getHeight() - padding * 2);
        }

        if (isHighlight && state == CellType.EMPTY) {
            g2.setColor(highlightColor == CellType.BLACK ? new Color(0, 0, 0, 50) : new Color(255, 255, 255, 50));
            int hPadding = 20;
            g2.fillOval(hPadding, hPadding, getWidth() - hPadding * 2, getHeight() - hPadding * 2);
        }
    }
}