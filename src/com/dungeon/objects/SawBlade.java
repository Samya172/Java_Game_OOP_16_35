package com.dungeon.objects;

import com.dungeon.entities.Player;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import com.dungeon.utils.AssetManager;
import com.dungeon.utils.SoundManager;

public class SawBlade extends GameObject implements Interactable {

    private double speed;
    private double minX;
    private double maxX;

    public SawBlade(double x, double y, double minX, double maxX) {
        this(x, y, minX, maxX, 2);
    }

    public SawBlade(double x, double y, double minX, double maxX, double speed) {
        super(x, y, 30, 30);

        this.minX = minX;
        this.maxX = maxX;
        this.speed = speed;
    }

    @Override
    public void update(double delta) {

        getPosition().add(speed, 0);

        if (getPosition().getX() <= minX ||
                getPosition().getX() + getWidth() >= maxX) {

            speed = -speed;
        }
    }

    @Override
    public void onInteract(Player player) {

        if (getBounds().intersects(player.getBounds())) {
            System.out.println("Hit by saw blade!");
            SoundManager.play("hit.wav");

            player.resetPosition();
        }
    }

    @Override
    public void render(Graphics2D g2d) {

        Image image = AssetManager.getImage("saw");
        if (image != null) {
            g2d.drawImage(image, (int) getPosition().getX(), (int) getPosition().getY(), getWidth(), getHeight(), null);
            return;
        }

        g2d.setColor(Color.GRAY);

        g2d.fillOval(
                (int) getPosition().getX(),
                (int) getPosition().getY(),
                getWidth(),
                getHeight());
    }
}
