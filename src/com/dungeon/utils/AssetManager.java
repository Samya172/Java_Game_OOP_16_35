package com.dungeon.utils;

import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;

public final class AssetManager {
    private static final Map<String, Image> IMAGES = new HashMap<>();

    private AssetManager() { }

    public static void loadImage(String name, String path) {
        try {
            Image image = ImageIO.read(new File(path));
            if (image == null) {
                System.err.println("Unsupported or empty image: " + path);
                return;
            }
            IMAGES.put(name, image);
        } catch (IOException e) {
            System.err.println("Could not load image " + path + ": " + e.getMessage());
        }
    }

    public static Image getImage(String name) {
        return IMAGES.get(name);
    }
}
