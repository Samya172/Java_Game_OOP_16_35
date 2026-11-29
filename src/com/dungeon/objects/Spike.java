package com.dungeon.objects;

import com.dungeon.entities.Player;
import java.awt.Color;
import java.awt.Graphics2D;

public class Spike extends GameObject implements Interactable {

    public Spike(double x, double y) {
        super(x, y, 50, 20);
    }

    @Override
    public void onInteract(Player player) {

        if (getBounds().intersects(player.getBounds())) {
            System.out.println("You touched the spikes!");

            player.resetPosition();
        }
    }

    @Override
    public void update(double delta) {
    }

    @Override
    public void render(Graphics2D g2d) {

        g2d.setColor(Color.RED);

        int x = (int) getPosition().getX();
        int y = (int) getPosition().getY();

        int[] xPoints = {x, x + 25, x + 50};
        int[] yPoints = {y + 20, y, y + 20};

        g2d.fillPolygon(xPoints, yPoints, 3);
    }
}