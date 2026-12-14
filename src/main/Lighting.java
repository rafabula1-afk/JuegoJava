package main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.MultipleGradientPaint;
import java.awt.RadialGradientPaint;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;

/**
 * Dark filter for the cave, the dungeon and the boss room. The light follows
 * the player so the world is readable around the character while the rest
 * stays in shadows.
 */
public class Lighting {

    GamePanel gp;
    private BufferedImage cachedLightMap;
    private int lastCx = Integer.MIN_VALUE;
    private int lastCy = Integer.MIN_VALUE;
    private float lastRadius = -1f;
    private float lastDarkness = -1f;

    public Lighting(GamePanel gp) {
        this.gp = gp;
    }

    private void rebuildLightMap(int cx, int cy, float radius, float darkness) {
        if (cachedLightMap == null
                || cachedLightMap.getWidth() != gp.screenWidth
                || cachedLightMap.getHeight() != gp.screenHeight) {
            cachedLightMap = new BufferedImage(gp.screenWidth, gp.screenHeight, BufferedImage.TYPE_INT_ARGB);
        }

        Graphics2D lg2 = cachedLightMap.createGraphics();
        lg2.setBackground(new Color(0, 0, 0, 0));
        lg2.clearRect(0, 0, gp.screenWidth, gp.screenHeight);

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
            lg2.setPaint(paint);
            lg2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
        } catch (Exception e) {
            lg2.setColor(new Color(0, 0, 0, (int) (darkness * 255)));
            lg2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
        }

        lg2.dispose();
        lastCx = cx;
        lastCy = cy;
        lastRadius = radius;
        lastDarkness = darkness;
    }

    public void draw(Graphics2D g2) {

        boolean inCave = gp.currentMap == gp.mapOutside
                && gp.player.worldX >= gp.tileSize * 8
                && gp.player.worldX < gp.tileSize * 13
                && gp.player.worldY >= gp.tileSize * 7
                && gp.player.worldY < gp.tileSize * 13;

        boolean inWitchRoom = gp.currentMap == gp.mapDungeon
                && gp.player.worldX >= gp.tileSize * 18
                && gp.player.worldX < gp.tileSize * 33
                && gp.player.worldY >= gp.tileSize * 22
                && gp.player.worldY < gp.tileSize * 31;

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
            darkness = 0.68f;
            radius = gp.tileSize * 6.5f;
        }

        int cx = gp.player.screenX + gp.tileSize / 2;
        int cy = gp.player.screenY + gp.tileSize / 2;

        if (Math.abs(cx - lastCx) >= 2 || Math.abs(cy - lastCy) >= 2
                || radius != lastRadius || darkness != lastDarkness || cachedLightMap == null) {
            rebuildLightMap(cx, cy, radius, darkness);
        }

        g2.drawImage(cachedLightMap, 0, 0, null);
    }
}