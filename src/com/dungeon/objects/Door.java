package com.dungeon.objects;

import com.dungeon.entities.Player;
import java.awt.Color;
import java.awt.Graphics2D;

public class Door extends GameObject implements Interactable {

    private boolean open;

    public Door(double x, double y) {
        super(x, y, 40, 60);
        open = false;
    }

    @Override
    public void onInteract(Player player) {

        if (getBounds().intersects(player.getBounds())) {

            if (player.hasKey()) {
                open = true;
                System.out.println("Door unlocked! You escaped!");
            } else {
                System.out.println("You need a key!");
            }
        }
    }

    public boolean isOpen() {
        return open;
    }

    @Override
    public void update(double delta) {
    }

    @Override
    public void render(Graphics2D g2d) {

        if (open) {
            g2d.setColor(Color.GREEN);
        } else {
            g2d.setColor(Color.BLUE);
        }

        g2d.fillRect(
            (int) getPosition().getX(),
            (int) getPosition().getY(),
            getWidth(),
            getHeight()
        );
    }
}