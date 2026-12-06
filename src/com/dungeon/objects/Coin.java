package com.dungeon.objects;

import com.dungeon.entities.Player;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import com.dungeon.utils.AssetManager;
import com.dungeon.utils.SoundManager;

public class Coin extends GameObject implements Interactable {

    private boolean collected;

    public Coin(double x, double y) {
        super(x, y, 16, 16);
        collected = false;
    }

    public boolean isCollected() {
        return collected;
    }

    @Override
    public void onInteract(Player player) {
        if (!collected && getBounds().intersects(player.getBounds())) {
            collected = true;
            SoundManager.play("coin.wav");

            System.out.println("Coin collected!");
        }
    }

    @Override
    public void update(double delta) {
    }

    @Override
    public void render(Graphics2D g2d) {

        if (!collected) {

            Image image = AssetManager.getImage("coin");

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
}
