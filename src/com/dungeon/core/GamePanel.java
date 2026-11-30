package com.dungeon.core;

import com.dungeon.entities.Monster;
import com.dungeon.entities.Player;
import com.dungeon.objects.Coin;
import com.dungeon.objects.Door;
import com.dungeon.objects.KeyItem;
import com.dungeon.objects.SawBlade;
import com.dungeon.objects.Spike;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JPanel;
import javax.swing.Timer;
import com.dungeon.utils.AssetManager;
import com.dungeon.utils.SoundManager;
import java.awt.Image;

public class GamePanel extends JPanel {

    private Player player;
    private Rectangle ground, plat1, plat2;
    private Coin coin;
    private Spike spike;
    private Monster monster;
    private SawBlade sawBlade;
    private KeyItem keyItem;
    private Door door;

    private void loadAssets() {

        AssetManager.loadImage("player", "assets/images/player.png");
        AssetManager.loadImage("monster", "assets/images/monster.png");
        AssetManager.loadImage("coin", "assets/images/coin.png");
        AssetManager.loadImage("key", "assets/images/key.png");
        AssetManager.loadImage("door", "assets/images/door.png");
        AssetManager.loadImage("spike", "assets/images/spike.png");
        AssetManager.loadImage("saw", "assets/images/saw.png");
        AssetManager.loadImage("background", "assets/images/background.png");
        AssetManager.loadImage("ground", "assets/images/ground.png");
        AssetManager.loadImage("platform", "assets/images/platform.png");
    }

    public GamePanel() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.DARK_GRAY);
        setFocusable(true);
        loadAssets();

        resetGame();
        SoundManager.play("background.wav");

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_A)
                    player.left = true;
                if (e.getKeyCode() == KeyEvent.VK_D)
                    player.right = true;
                if (e.getKeyCode() == KeyEvent.VK_SPACE)
                    player.jump();
                if (e.getKeyCode() == KeyEvent.VK_R)
                    resetGame();
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_A)
                    player.left = false;
                if (e.getKeyCode() == KeyEvent.VK_D)
                    player.right = false;
            }
        });

        new Timer(16, e -> {
            if (!door.isOpen() && player.lives > 0) {
                player.onGround = false;
                player.update(0.016);
                player.checkLanding(ground);
                player.checkLanding(plat1);
                player.checkLanding(plat2);

                // Come back from opposite side
                if (player.getPosition().getX() + player.getWidth() < 0)
                    player.getPosition().setX(800);
                if (player.getPosition().getX() > 800)
                    player.getPosition().setX(-player.getWidth());
                if (player.getPosition().getY() + player.getHeight() < 0)
                    player.getPosition().setY(600);
                if (player.getPosition().getY() > 600)
                    player.getPosition().setY(-player.getHeight());

                coin.onInteract(player);
                spike.onInteract(player);

                monster.update(0.016);
                if (monster.getBounds().intersects(player.getBounds())) {
                    SoundManager.play("hit.wav");
                    player.resetPosition();
                }

                sawBlade.update(0.016);
                sawBlade.onInteract(player);

                keyItem.onInteract(player);
                door.onInteract(player);
            }
            repaint();
        }).start();
    }

    private void resetGame() {
        player = new Player(50, 480);
        ground = new Rectangle(0, 550, 800, 50);
        plat1 = new Rectangle(220, 430, 220, 20);
        plat2 = new Rectangle(480, 310, 240, 20);

        coin = new Coin(260, 400);
        spike = new Spike(350, 530);
        monster = new Monster(450, 520, 450, 750);
        sawBlade = new SawBlade(230, 400, 220, 440);
        keyItem = new KeyItem(510, 280);
        door = new Door(660, 250);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        Image bgImage = AssetManager.getImage("background");
        if (bgImage != null) {
            g2d.drawImage(bgImage, 0, 0, getWidth(), getHeight(), null);
        }

        Image groundImg = AssetManager.getImage("ground");
        if (groundImg != null) {
            g2d.drawImage(groundImg, ground.x, ground.y, ground.width, ground.height, null);
        } else {
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.fillRect(ground.x, ground.y, ground.width, ground.height);
        }

        Image platImg = AssetManager.getImage("platform");
        if (platImg != null) {
            g2d.drawImage(platImg, plat1.x, plat1.y, plat1.width, plat1.height, null);
            g2d.drawImage(platImg, plat2.x, plat2.y, plat2.width, plat2.height, null);
        } else {
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.fillRect(plat1.x, plat1.y, plat1.width, plat1.height);
            g2d.fillRect(plat2.x, plat2.y, plat2.width, plat2.height);
        }



        door.render(g2d);
        keyItem.render(g2d);
        coin.render(g2d);
        spike.render(g2d);
        sawBlade.render(g2d);
        monster.render(g2d);
        player.render(g2d);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        int score = coin.isCollected() ? 10 : 0;
        g2d.drawString("Score: " + score + "   Lives: " + player.lives + "   Key: " + player.hasKey(), 20, 25);

        g2d.setFont(new Font("Arial", Font.BOLD, 36));
        if (door.isOpen()) {
            g2d.setColor(Color.GREEN);
            g2d.drawString("YOU WIN! Press R to Restart", 160, 280);
        } else if (player.lives <= 0) {
            g2d.setColor(Color.RED);
            g2d.drawString("GAME OVER! Press R to Restart", 140, 280);
        }
    }
}