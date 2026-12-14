package main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.MultipleGradientPaint;
import java.awt.RadialGradientPaint;
import java.awt.geom.Point2D;

/**
 * Dark filter for the cave, the dungeon and the boss room. The light follows
 * the player so the world is readable around the character while the rest
 * stays in shadows.
 */
public class Lighting {

    GamePanel gp;

    public Lighting(GamePanel gp) {
        this.gp = gp;
    }

    public void draw(Graphics2D g2) {

        boolean inCave = gp.currentMap == gp.mapOutside
                && gp.player.worldX >= gp.tileSize * 8
                && gp.player.worldX < gp.tileSize * 13
                && gp.player.worldY >= gp.tileSize * 7
                && gp.player.worldY < gp.tileSize * 13;

        // The witch's room inside the dungeon is a normal, lit room.
        boolean inWitchRoom = gp.currentMap == gp.mapDungeon
                && gp.player.worldX >= gp.tileSize * 18
                && gp.player.worldX < gp.tileSize * 33
                && gp.player.worldY >= gp.tileSize * 22
                && gp.player.worldY < gp.tileSize * 31;

        // Interiors are lit; only the cave, dungeon and boss room are dark.
        if (inCave == false && inWitchRoom == false
                && gp.currentMap != gp.mapDungeon && gp.currentMap != gp.mapBossRoom) {
            return;
        }

        if (inWitchRoom == true) {
            return;
        }

        float darkness;
        float radius;

        if (inCave == true) {
            darkness = 0.90f;
            radius = gp.tileSize * 4.0f;
        }
        else if (gp.currentMap == gp.mapDungeon) {
            darkness = 0.93f;
            radius = gp.tileSize * 4.2f;
        }
        else {
            // Boss room: dark but clearly visible
            darkness = 0.68f;
            radius = gp.tileSize * 6.5f;
        }

        int cx = gp.player.screenX + gp.tileSize / 2;
        int cy = gp.player.screenY + gp.tileSize / 2;

        float[] fractions = {0.0f, 0.55f, 1.0f};
        Color[] colors = {
            new Color(0, 0, 0, 0),
            new Color(0, 0, 0, (int) (darkness * 255 * 0.55f)),
            new Color(0, 0, 0, (int) (darkness * 255))
        };

        try {
            RadialGradientPaint paint = new RadialGradientPaint(
                new Point2D.Float(cx, cy), radius, fractions, colors,
                MultipleGradientPaint.CycleMethod.NO_CYCLE);
            g2.setPaint(paint);
            g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
        } catch (Exception e) {
            // Fallback: flat darkness
            g2.setColor(new Color(0, 0, 0, (int) (darkness * 255)));
            g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
        }

        g2.setPaint(null);
    }
}
