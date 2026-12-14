package main;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sound {

    Clip clip;
    URL[] soundURL = new URL[30];
    Clip[] clips = new Clip[30];

    public Sound() {

        soundURL[0] = getClass().getResource("/res/sound/BlueBoyAdventure.wav");
        soundURL[1] = getClass().getResource("/res/sound/coin.wav");
        soundURL[2] = getClass().getResource("/res/sound/powerup.wav");
        soundURL[3] = getClass().getResource("/res/sound/unlock.wav");
        soundURL[4] = getClass().getResource("/res/sound/fanfare.wav");
        soundURL[5] = getClass().getResource("/res/sound/armorEquip.wav");
        soundURL[6] = getClass().getResource("/res/sound/hitmonster.wav");
        soundURL[7] = getClass().getResource("/res/sound/receivedamage.wav");
        soundURL[8] = getClass().getResource("/res/sound/blocked.wav");
        soundURL[9] = getClass().getResource("/res/sound/stairs.wav");
        soundURL[10] = getClass().getResource("/res/sound/speak.wav");
        soundURL[11] = getClass().getResource("/res/sound/parry.wav");
        soundURL[12] = getClass().getResource("/res/sound/dooropen.wav");
        soundURL[13] = getClass().getResource("/res/sound/Dungeon.wav");
        soundURL[14] = getClass().getResource("/res/sound/FinalBattle.wav");
        soundURL[15] = getClass().getResource("/res/sound/Merchant.wav");
        soundURL[16] = getClass().getResource("/res/sound/gameover.wav");
        soundURL[17] = getClass().getResource("/res/sound/levelup.wav");
        soundURL[18] = getClass().getResource("/res/sound/sleep.wav");

        preloadClips();
    }

    private void preloadClips() {
        for (int i = 0; i < soundURL.length; i++) {
            if (soundURL[i] == null) {
                continue;
            }
            try (AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i])) {
                Clip c = AudioSystem.getClip();
                c.open(ais);
                clips[i] = c;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setFile(int i) {

        if (i < 0 || i >= clips.length || clips[i] == null) {
            clip = null;
            return;
        }

        clip = clips[i];
        clip.stop();
        clip.setFramePosition(0);
    }

    public void play() {
        if (clip != null) {
            clip.setFramePosition(0);
            clip.start();
        }
    }

    public void loop() {
        if (clip != null) {
            clip.setFramePosition(0);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public void stop() {
        if (clip != null) {
            clip.stop();
        }
    }
}