package com.dungeon.entities;

import com.dungeon.utils.AssetManager;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;

public class Player extends Entity {

    public boolean left, right;

    public boolean hasKey;
    public int lives = 3;

    private static final double SPEED = 300;
    private static final double GRAVITY = 2160;
    private static final double JUMP_FORCE = -950;

    private final double spawnX;
    private final double spawnY;

    public Player(double x, double y) {
        super(x, y, 30, 30);

        spawnX = x;
        spawnY = y;
    }

    // ================= MOVEMENT =================

    @Override
    public void update(double delta) {

        if (left) {
            velocity.setX(-SPEED);
        } else if (right) {
            velocity.setX(SPEED);
        } else {
            velocity.setX(0);
        }

        // Apply gravity
        velocity.setY(velocity.getY() + GRAVITY * delta);

        // Update player position
        getPosition().add(
            velocity.getX() * delta,
            velocity.getY() * delta
        );
    }

    // ================= JUMP =================

    public void jump() {

        if (onGround) {
            velocity.setY(JUMP_FORCE);
            onGround = false;
        }
    }

    // ================= PLATFORM COLLISION =================

    public void checkLanding(Rectangle platform, double previousY) {

        double currentBottom = getPosition().getY() + getHeight();
        double previousBottom = previousY + getHeight();

        double playerLeft = getPosition().getX();
        double playerRight = playerLeft + getWidth();

        boolean horizontalOverlap =
            playerRight > platform.x &&
            playerLeft < platform.x + platform.width;

        boolean crossedPlatform =
            previousBottom <= platform.y &&
            currentBottom >= platform.y;

        if (horizontalOverlap &&
            crossedPlatform &&
            velocity.getY() >= 0) {

            getPosition().setY(platform.y - getHeight());

            velocity.setY(0);
            onGround = true;
        }
    }

    // ================= PLAYER RESET =================

    public void resetPosition() {

        lives--;

        getPosition().setX(spawnX);
        getPosition().setY(spawnY);

        velocity.setX(0);
        velocity.setY(0);

        onGround = false;

        left = false;
        right = false;
    }

    // ================= NEXT LEVEL =================

    public void prepareForNextLevel() {

        getPosition().setX(spawnX);
        getPosition().setY(spawnY);

        velocity.setX(0);
        velocity.setY(0);

        onGround = false;

        hasKey = false;

        left = false;
        right = false;
    }

    // ================= KEY =================

    public boolean hasKey() {
        return hasKey;
    }

    public void setHasKey(boolean hasKey) {
        this.hasKey = hasKey;
    }

    // ================= RENDERING =================

    @Override
    public void render(Graphics2D g2d) {

        int x = (int) getPosition().getX();
        int y = (int) getPosition().getY();

        Image playerImage = AssetManager.getImage("player");

        if (playerImage != null) {

            g2d.drawImage(
                playerImage,
                x,
                y,
                getWidth(),
                getHeight(),
                null
            );

        } else {

            // Fallback if player.png cannot be loaded
            g2d.setColor(Color.RED);

            g2d.fillRoundRect(
                x,
                y,
                getWidth(),
                getHeight(),
                8,
                8
            );
        }
    }
}