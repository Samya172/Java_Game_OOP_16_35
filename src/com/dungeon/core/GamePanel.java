package com.dungeon.core;

import com.dungeon.entities.Monster;
import com.dungeon.entities.Player;

import com.dungeon.objects.Coin;
import com.dungeon.objects.KeyItem;
import com.dungeon.objects.Door;
import com.dungeon.objects.Spike;
import com.dungeon.objects.SawBlade;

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

    // New game objects
    private KeyItem key;
    private Door door;

    private Spike spike;
    private SawBlade sawBlade;

    private boolean gameWon;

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

        // Create new objects
        key = new KeyItem(650, 510);

        door = new Door(740, 490);

        spike = new Spike(250, 530);

        sawBlade = new SawBlade(350, 500, 350, 500);

        gameWon = false;

        // Keyboard controls
        addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_A) {
                    player.left = true;
                }

                if (e.getKeyCode() == KeyEvent.VK_D) {
                    player.right = true;
                }

                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    player.jump();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_A) {
                    player.left = false;
                }

                if (e.getKeyCode() == KeyEvent.VK_D) {
                    player.right = false;
                }
            }
        });

        // Game loop
        new Timer(16, e -> {

            if (gameWon) {
                repaint();
                return;
            }

            player.onGround = false;

            player.update(0.016);

            player.checkLanding(ground);
            player.checkLanding(platform);

            // Coin interactions
            for (Coin coin : coins) {
                coin.onInteract(player);
            }

            // Monster
            monster.update(0.016);
            monster.onInteract(player);

            // New object interactions
            key.onInteract(player);

            door.onInteract(player);

            spike.onInteract(player);

            sawBlade.update(0.016);
            sawBlade.onInteract(player);

            // Check winning condition
            if (door.isOpen()) {
                gameWon = true;
                System.out.println("YOU WIN!");
            }

            repaint();

        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        // Ground and platform
        g2d.setColor(Color.LIGHT_GRAY);

        g2d.fillRect(
            ground.x, ground.y,
            ground.width, ground.height
        );

        g2d.fillRect(
            platform.x, platform.y,
            platform.width, platform.height
        );

        // Coins
        for (Coin coin : coins) {
            coin.render(g2d);
        }

        // Existing objects
        monster.render(g2d);

        // New objects
        key.render(g2d);

        door.render(g2d);

        spike.render(g2d);

        sawBlade.render(g2d);

        // Player
        player.render(g2d);

        // HUD
        g2d.setColor(Color.WHITE);

        g2d.drawString(
            "Key: " + (player.hasKey() ? "Collected" : "Not collected"),
            20, 30
        );

        // Winning screen
        if (gameWon) {

            g2d.setColor(Color.GREEN);

            g2d.drawString(
                "YOU ESCAPED THE DUNGEON!",
                280, 250
            );
        }
    }
}