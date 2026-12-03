package com.dungeon.core;

import com.dungeon.entities.Monster;
import com.dungeon.entities.Player;
import com.dungeon.objects.*;

import com.dungeon.utils.AssetManager;
import com.dungeon.utils.SoundManager;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.KeyStroke;

public class GamePanel extends JPanel {

    private Player player;

    private Rectangle ground;
    private Rectangle[] platforms;

    private List<Coin> coins = new ArrayList<>();
    private List<Spike> spikes = new ArrayList<>();
    private List<Monster> monsters = new ArrayList<>();
    private List<SawBlade> sawBlades = new ArrayList<>();

    private KeyItem keyItem;
    private Door door;

    private int level = 1;
    private int coinsCollected = 0;
    private int coinTarget = 5;

    private int spawnCounter = 0;
    private final int SPAWN_DELAY = 90;

    private boolean gameCompleted = false;

    private Random random = new Random();

    private Point[] coinSpawnPoints;

    private int keyX, keyY;
    private int doorX, doorY;

    private long lastUpdateTime = System.nanoTime();

    // ================= ASSET LOADING =================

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

    // ================= CONSTRUCTOR =================

    public GamePanel() {

        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.DARK_GRAY);
        setFocusable(true);

        loadAssets();

        player = new Player(50, 480);

        loadLevel(1);

        SoundManager.play("background.wav");

        setupKeyBindings();

        Timer gameTimer = new Timer(16, e -> updateGame());
        gameTimer.start();
    }

    // ================= LEVEL CONFIGURATION =================

    private void loadLevel(int selectedLevel) {

        level = selectedLevel;

        coinsCollected = 0;
        spawnCounter = 0;

        coins.clear();
        spikes.clear();
        monsters.clear();
        sawBlades.clear();

        keyItem = null;
        door = null;

        player.prepareForNextLevel();

        ground = new Rectangle(0, 550, 800, 50);

        // ================= LEVEL 1 =================

        if (level == 1) {

            coinTarget = 5;

            platforms = new Rectangle[] {
                new Rectangle(220, 430, 220, 20),
                new Rectangle(480, 310, 240, 20)
            };

            spikes.add(new Spike(350, 530));

            monsters.add(new Monster(450, 520, 450, 750));

            sawBlades.add(new SawBlade(230, 400, 220, 440));

            coinSpawnPoints = new Point[] {
                new Point(80, 520),
                new Point(260, 400),
                new Point(530, 280),
                new Point(400, 520),
                new Point(650, 520),
                new Point(700, 280)
            };

            keyX = 510;
            keyY = 280;

            doorX = 660;
            doorY = 250;
        }

        // ================= LEVEL 2 =================

        else if (level == 2) {

            coinTarget = 8;

            platforms = new Rectangle[] {
                new Rectangle(90, 455, 150, 20),
                new Rectangle(310, 385, 100, 20),
                new Rectangle(470, 430, 160, 20),
                new Rectangle(350, 290, 110, 20),
                new Rectangle(570, 235, 150, 20)
            };

            spikes.add(new Spike(170, 530));
            spikes.add(new Spike(390, 530));
            spikes.add(new Spike(600, 530));

            monsters.add(new Monster(270, 520, 250, 430));
            monsters.add(new Monster(520, 295, 500, 620));

            sawBlades.add(new SawBlade(150, 410, 100, 260));
            sawBlades.add(new SawBlade(400, 340, 320, 500));

            coinSpawnPoints = new Point[] {
                new Point(120, 430),
                new Point(340, 365),
                new Point(530, 300),
                new Point(680, 225),
                new Point(450, 520),
                new Point(720, 520),
                new Point(200, 520)
            };

            keyX = 690;
            keyY = 220;

            doorX = 740;
            doorY = 190;
        }

        // ================= LEVEL 3 =================

        else if (level == 3) {

            coinTarget = 12;

            platforms = new Rectangle[] {
                new Rectangle(70, 460, 180, 20),
                new Rectangle(300, 390, 100, 20),
                new Rectangle(500, 435, 140, 20),
                new Rectangle(390, 320, 110, 20),
                new Rectangle(160, 260, 130, 20),
                new Rectangle(390, 200, 100, 20),
                new Rectangle(630, 260, 150, 20)
            };

            spikes.add(new Spike(100, 530));
            spikes.add(new Spike(250, 530));
            spikes.add(new Spike(400, 530));
            spikes.add(new Spike(550, 530));
            spikes.add(new Spike(700, 530));

            monsters.add(new Monster(180, 520, 150, 350));
            monsters.add(new Monster(430, 520, 380, 580));
            monsters.add(new Monster(490, 320, 480, 610));

            sawBlades.add(new SawBlade(100, 420, 70, 250));
            sawBlades.add(new SawBlade(300, 260, 270, 410));
            sawBlades.add(new SawBlade(500, 200, 450, 620));

            coinSpawnPoints = new Point[] {
                new Point(100, 445),
                new Point(310, 385),
                new Point(510, 325),
                new Point(300, 265),
                new Point(480, 205),
                new Point(680, 155),
                new Point(200, 520),
                new Point(400, 520),
                new Point(600, 520)
            };

            keyX = 700;
            keyY = 150;

            doorX = 740;
            doorY = 120;
        }

        spawnCoin();

        door = new Door(doorX, doorY);

        // Reset timing when a new level starts
        lastUpdateTime = System.nanoTime();
    }

    // ================= KEYBOARD CONTROLS =================

    private void setupKeyBindings() {

        InputMap input = getInputMap(
            JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        ActionMap actions = getActionMap();

        // Move left
        input.put(KeyStroke.getKeyStroke("pressed A"), "leftPressed");
        input.put(KeyStroke.getKeyStroke("released A"), "leftReleased");

        actions.put("leftPressed", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.left = true;
            }
        });

        actions.put("leftReleased", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.left = false;
            }
        });

        // Move right
        input.put(KeyStroke.getKeyStroke("pressed D"), "rightPressed");
        input.put(KeyStroke.getKeyStroke("released D"), "rightReleased");

        actions.put("rightPressed", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.right = true;
            }
        });

        actions.put("rightReleased", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.right = false;
            }
        });

        // Jump
        input.put(KeyStroke.getKeyStroke("pressed SPACE"), "jump");

        actions.put("jump", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.jump();
            }
        });

        // Restart
        input.put(KeyStroke.getKeyStroke("pressed R"), "restart");

        actions.put("restart", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetGame();
            }
        });
    }

    // ================= COIN SPAWNING =================

    private void spawnCoin() {

        if (coinsCollected >= coinTarget) {
            return;
        }

        if (coins.size() >= 3) {
            return;
        }

        Point position = coinSpawnPoints[
            random.nextInt(coinSpawnPoints.length)
        ];

        coins.add(new Coin(position.x, position.y));
    }

    // ================= SCREEN WRAPPING =================

    private void handleScreenWrapping() {

        double x = player.getPosition().getX();

        int screenWidth = getWidth();

        if (screenWidth <= 0) {
            screenWidth = 800;
        }

        // Player exits from the LEFT.
        // Reappear fully inside the RIGHT edge.
        if (x + player.getWidth() <= 0) {

            player.getPosition().setX(
                screenWidth - player.getWidth()
            );
        }

        // Player exits from the RIGHT.
        // Reappear fully inside the LEFT edge.
        else if (x >= screenWidth) {

            player.getPosition().setX(0);
        }
    }

    // ================= GAME UPDATE =================

    private void updateGame() {

        if (player.lives <= 0 || gameCompleted) {
            repaint();
            return;
        }

        if (door.isOpen()) {

            if (level < 3) {
                loadLevel(level + 1);
            } else {
                gameCompleted = true;
            }

            repaint();
            return;
        }

        // Calculate delta time in seconds
        long currentTime = System.nanoTime();

        double delta =
            (currentTime - lastUpdateTime) / 1_000_000_000.0;

        lastUpdateTime = currentTime;

        // Prevent unusually large movement after a pause
        delta = Math.min(delta, 0.05);

        // ================= PLAYER MOVEMENT =================

        // 1. Save the player's previous Y position
        double previousY = player.getPosition().getY();

        // 2. Assume the player is in the air
        player.onGround = false;

        // 3. Update movement and gravity
        player.update(delta);

        // 4. Wrap BEFORE collision detection
        handleScreenWrapping();

        // 5. Check landing on the ground
        player.checkLanding(ground, previousY);

        // 6. Check landing on every platform
        for (Rectangle platform : platforms) {
            player.checkLanding(platform, previousY);
        }

        // ================= COIN COLLECTION =================

        Iterator<Coin> coinIterator = coins.iterator();

        while (coinIterator.hasNext()) {

            Coin coin = coinIterator.next();

            coin.onInteract(player);

            if (coin.isCollected()) {

                coinsCollected++;

                coinIterator.remove();

                System.out.println("Coins: " + coinsCollected);
            }
        }

        // Automatically generate coins
        if (coinsCollected < coinTarget) {

            spawnCounter++;

            if (spawnCounter >= SPAWN_DELAY) {

                spawnCoin();

                spawnCounter = 0;
            }
        }

        // ================= KEY GENERATION =================

        if (coinsCollected >= coinTarget && keyItem == null) {

            keyItem = new KeyItem(keyX, keyY);

            System.out.println("KEY GENERATED!");
        }

        // Collect key
        if (keyItem != null) {
            keyItem.onInteract(player);
        }

        // ================= HAZARDS =================

        for (Monster monster : monsters) {

            monster.update(delta);

            if (monster.getBounds().intersects(player.getBounds())) {

                player.resetPosition();

                break;
            }
        }

        for (SawBlade saw : sawBlades) {

            saw.update(delta);

            saw.onInteract(player);
        }

        for (Spike spike : spikes) {

            spike.onInteract(player);
        }

        // ================= DOOR INTERACTION =================

        door.onInteract(player);

        repaint();
    }

    // ================= RESET GAME =================

    private void resetGame() {

        player = new Player(50, 480);

        gameCompleted = false;

        lastUpdateTime = System.nanoTime();

        loadLevel(1);
    }

    // ================= RENDERING =================

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        // Background
        Image bgImage = AssetManager.getImage("background");

        if (bgImage != null) {

            g2d.drawImage(
                bgImage,
                0, 0,
                getWidth(), getHeight(),
                null
            );
        }

        // Ground
        Image groundImg = AssetManager.getImage("ground");

        if (groundImg != null) {

            g2d.drawImage(
                groundImg,
                ground.x, ground.y,
                ground.width, ground.height,
                null
            );

        } else {

            g2d.setColor(Color.LIGHT_GRAY);
            g2d.fill(ground);
        }

        // Platforms
        Image platformImg = AssetManager.getImage("platform");

        for (Rectangle platform : platforms) {

            if (platformImg != null) {

                g2d.drawImage(
                    platformImg,
                    platform.x, platform.y,
                    platform.width, platform.height,
                    null
                );

            } else {

                g2d.setColor(Color.LIGHT_GRAY);
                g2d.fill(platform);
            }
        }

        // Coins
        for (Coin coin : coins) {
            coin.render(g2d);
        }

        // Spikes
        for (Spike spike : spikes) {
            spike.render(g2d);
        }

        // Monsters
        for (Monster monster : monsters) {
            monster.render(g2d);
        }

        // Saw blades
        for (SawBlade saw : sawBlades) {
            saw.render(g2d);
        }

        // Key
        if (keyItem != null) {
            keyItem.render(g2d);
        }

        // Door
        door.render(g2d);

        // Player (now renders player.png)
        player.render(g2d);

        // ================= HUD =================

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 17));

        g2d.drawString("LEVEL: " + level, 20, 25);

        g2d.setColor(Color.YELLOW);

        g2d.drawString(
            "COINS: " + coinsCollected + " / " + coinTarget,
            150, 25
        );

        g2d.setColor(
            player.hasKey() ? Color.GREEN : Color.LIGHT_GRAY
        );

        g2d.drawString(
            "KEY: " + (
                player.hasKey()
                    ? "FOUND"
                    : (keyItem == null ? "NOT GENERATED" : "AVAILABLE")
            ),
            350, 25
        );

        g2d.setColor(Color.WHITE);

        g2d.drawString("LIVES: " + player.lives, 600, 25);

        // ================= WIN / LOSE =================

        g2d.setFont(new Font("Arial", Font.BOLD, 36));

        if (gameCompleted) {

            g2d.setColor(Color.GREEN);

            g2d.drawString(
                "YOU COMPLETED ALL LEVELS!",
                100, 280
            );

        } else if (player.lives <= 0) {

            g2d.setColor(Color.RED);

            g2d.drawString(
                "GAME OVER! Press R to Restart",
                100, 280
            );
        }
    }
}