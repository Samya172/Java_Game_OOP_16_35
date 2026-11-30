
package com.dungeon.utils;

import javax.sound.sampled.*;
import java.io.File;

public class SoundManager {

    public static void play(String name) {
        try {
            File file = new File("assets/sounds/" + name);

            AudioInputStream audio =
                AudioSystem.getAudioInputStream(file);

            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();

            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });

        } catch (Exception e) {
            System.out.println("Sound error: " + name);
            e.printStackTrace();
        }
    }
}
