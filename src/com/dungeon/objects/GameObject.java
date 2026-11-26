
package com.dungeon.objects;

import com.dungeon.utils.Vector2D;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public abstract class GameObject {

    private Vector2D position;
    private int width;
    private int height;

    public GameObject(double x, double y, int width, int height) {
        position = new Vector2D(x, y);
        this.width = width;
        this.height = height;
    }

    public Vector2D getPosition() {
        return position;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Rectangle getBounds() {
        return new Rectangle(
            (int) position.getX(),
            (int) position.getY(),
            width,
            height
        );
    }

    public abstract void update(double delta);

    public abstract void render(Graphics2D g2d);
}
