package com.dungeon.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Player extends Entity {

    public boolean left, right;

    private boolean hasKey;

    public Player(double x, double y) {
        super(x, y, 30, 30);

        hasKey = false;
    }

    public boolean hasKey() {
        return hasKey;
    }

    public void setHasKey(boolean hasKey) {
        this.hasKey = hasKey;
    }

    public void jump() {

        if (onGround) {
            velocity.setY(-12);
            onGround = false;
        }
    }

    public void resetPosition() {

        getPosition().setX(100);
        getPosition().setY(400);

        velocity.setX(0);
        velocity.setY(0);

        onGround = false;
    }

    @Override
    public void update(double delta) {

        if (left) {
            velocity.setX(-5);
        }
        else if (right) {
            velocity.setX(5);
        }
        else {
            velocity.setX(0);
        }

        velocity.setY(velocity.getY() + 0.6);

        getPosition().add(velocity.getX(), velocity.getY());
    }

    public void checkLanding(Rectangle platform) {

        if (getBounds().intersects(platform) && velocity.getY() >= 0) {

            getPosition().setY(platform.y - getHeight());

            velocity.setY(0);

            onGround = true;
        }
    }

    @Override
    public void render(Graphics2D g2d) {

        int x = (int) getPosition().getX();
        int y = (int) getPosition().getY();

        g2d.setColor(Color.RED);

        g2d.fillRect(x, y, getWidth(), getHeight());
    }
}