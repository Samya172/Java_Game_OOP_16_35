package com.dungeon.entities;

import com.dungeon.objects.GameObject;
import com.dungeon.utils.Vector2D;

public abstract class Entity extends GameObject {

    protected Vector2D velocity;
    protected boolean onGround;

    public Entity(double x, double y, int width, int height) {
        super(x, y, width, height);
        velocity = new Vector2D(0, 0);
        onGround = false;
    }
}