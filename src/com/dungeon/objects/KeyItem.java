package com.dungeon.objects;

import com.dungeon.entities.Player;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import com.dungeon.utils.AssetManager;
import com.dungeon.utils.SoundManager;

public class KeyItem extends GameObject implements Interactable {

    private boolean collected;

    public KeyItem(double x, double y) {
        super(x, y, 20, 20);
        collected = false;
    }

    @Override
    public void onInteract(Player player) {

        if (!collected && getBounds().intersects(player.getBounds())) {
            collected = true;
            player.setHasKey(true);
            SoundManager.play("key.wav");

            System.out.println("Key collected!");
        }
    }

    @Override
    public void update(double delta) {
    }

    @Override
    public void render(Graphics2D g2d) {

        if (!collected) {
            Image image = AssetManager.getImage("key");
            if (image != null) {
                g2d.drawImage(image, (int) getPosition().getX(), (int) getPosition().getY(), getWidth(), getHeight(), null);
                return;
            }
            g2d.setColor(Color.ORANGE);

            g2d.fillRect(
                (int) getPosition().getX(),
                (int) getPosition().getY(),
                getWidth(),
                getHeight()
            );
        }
    }
}
