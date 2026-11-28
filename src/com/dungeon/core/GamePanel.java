package com.dungeon.core;

import com.dungeon.entities.Monster;
import com.dungeon.entities.Player;
import com.dungeon.objects.Coin;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel {

    private Player player;
    private Rectangle ground;
    private Rectangle platform;
    private List<Coin> coins;
    private Monster monster;

    public GamePanel() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.DARK_GRAY);
        setFocusable(true);

        player = new Player(100, 400);
        ground = new Rectangle(0, 550, 800, 50);
        platform = new Rectangle(300, 430, 200, 20);

        coins = new ArrayList<>();
        coins.add(new Coin(340, 400));
        coins.add(new Coin(420, 400));
        coins.add(new Coin(600, 520));

        monster = new Monster(450, 520, 450, 750);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_A) player.left = true;
                if (e.getKeyCode() == KeyEvent.VK_D) player.right = true;
                if (e.getKeyCode() == KeyEvent.VK_SPACE) player.jump();
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_A) player.left = false;
                if (e.getKeyCode() == KeyEvent.VK_D) player.right = false;
            }
        });

        new Timer(16, e -> {
            player.onGround = false;
            player.update(0.016);
            player.checkLanding(ground);
            player.checkLanding(platform);

            for (Coin coin : coins) {
                coin.onInteract(player);
            }

            monster.update(0.016);
            monster.onInteract(player);

            repaint();
        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(ground.x, ground.y, ground.width, ground.height);
        g2d.fillRect(platform.x, platform.y, platform.width, platform.height);

        for (Coin coin : coins) {
            coin.render(g2d);
        }

        monster.render(g2d);
        player.render(g2d);
    }
}