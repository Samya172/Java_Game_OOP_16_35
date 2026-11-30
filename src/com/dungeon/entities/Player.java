package com.dungeon.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import com.dungeon.utils.AssetManager;
import com.dungeon.utils.SoundManager;

public class Player extends Entity {

    public boolean left, right;
    private boolean hasKey;
    public int lives = 3;

    public Player(double x, double y) {
        super(x, y, 30, 30);
    }

    public boolean hasKey() {
        return hasKey;
    }

    public void setHasKey(boolean hasKey) {
        this.hasKey = hasKey;
    }

    public void prepareForNextLevel() {
        getPosition().setX(50);
        getPosition().setY(480);

        velocity.setX(0);
        velocity.setY(0);

        onGround = false;
        left = false;
        right = false;

        hasKey = false;
    }

    public void resetPosition() {
        getPosition().setX(50);
        getPosition().setY(480);
        velocity.setX(0);
        velocity.setY(0);
        lives--;
        SoundManager.play("hit.wav");
    }

    public void jump() {
        if (onGround) {
            velocity.setY(-850);
            onGround = false;

            SoundManager.play("jump.wav");
        }
    }

    @Override
    public void update(double delta) {

        // Horizontal movement: 5 pixels per frame at 60 FPS
        double speed = 300;

        if (left) {
            velocity.setX(-speed);
        } else if (right) {
            velocity.setX(speed);
        } else {
            velocity.setX(0);
        }

        // Gravity
        double gravity = 2160;

        velocity.setY(velocity.getY() + gravity * delta);

        // Update position using elapsed time
        getPosition().add(
                velocity.getX() * delta,
                velocity.getY() * delta);
    }

    public void checkLanding(Rectangle platform, double previousY) {

        double currentBottom = getPosition().getY() + getHeight();
        double previousBottom = previousY + getHeight();

        double playerLeft = getPosition().getX();
        double playerRight = playerLeft + getWidth();

        boolean horizontalOverlap = playerRight > platform.x &&
                playerLeft < platform.x + platform.width;

        boolean crossedPlatform = previousBottom <= platform.y &&
                currentBottom >= platform.y;

        if (horizontalOverlap &&
                crossedPlatform &&
                velocity.getY() >= 0) {

            getPosition().setY(platform.y - getHeight());

            velocity.setY(0);
            onGround = true;
        }
    }

    @Override
    public void render(Graphics2D g2d) {

        Image image = AssetManager.getImage("player");

        if (image != null) {

            g2d.drawImage(
                    image,
                    (int) getPosition().getX(),
                    (int) getPosition().getY(),
                    getWidth(),
                    getHeight(),
                    null);
        }
    }
}
