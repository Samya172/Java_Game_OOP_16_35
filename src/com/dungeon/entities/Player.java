
package com.dungeon.entities;

import com.dungeon.objects.GameObject;
import java.awt.Color;
import java.awt.Graphics2D;

public class Player extends GameObject {

    public Player(double x, double y) {
        super(x, y, 30, 30);
    }

    @Override
    public void update(double delta) {
        // No movement yet.
    }

    @Override
    public void render(Graphics2D g2d) {
        int x = (int) getPosition().getX();
        int y = (int) getPosition().getY();

        g2d.setColor(Color.RED);
        g2d.fillRect(x, y, getWidth(), getHeight());
    }
}
