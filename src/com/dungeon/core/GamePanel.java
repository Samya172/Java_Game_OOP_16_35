
package com.dungeon.core;

import com.dungeon.entities.Player;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class GamePanel extends JPanel {

    private Player player;

    public GamePanel() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(java.awt.Color.DARK_GRAY);

        player = new Player(100, 100);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        player.render(g2d);
    }
}
