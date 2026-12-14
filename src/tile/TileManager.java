package tile;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.UtilityTool;

public class TileManager {

    GamePanel gp;
    public Tile[] tile;
    public int mapTileNum[][][];

    public TileManager(GamePanel gp) {
        this.gp = gp;

        tile = new Tile[60];
        mapTileNum = new int[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];

        getTileImage();

        loadMap("/res/maps/worldV2.txt", 0);
        loadMap("/res/maps/witchHut.txt", 1);
        loadMap("/res/maps/dungeon.txt", 2);
        loadMap("/res/maps/bossRoom.txt", 3);
    }

    public void getTileImage() {

        // PLACEHOLDER (0-9)
        for (int i = 0; i < 10; i++) {
            setup(i, "grass00", false);
        }

        setup(10, "grass00", false);
        setup(11, "grass01", false);

        // WATER 12-25
        for (int i = 12; i <= 25; i++) {
            setup(i, "water" + String.format("%02d", i - 12), true);
        }

        // ROAD 26-38
        for (int i = 26; i <= 38; i++) {
            setup(i, "road" + String.format("%02d", i - 26), false);
        }

        setup(39, "earth", false);
        setup(40, "wall", true);
        setup(41, "tree", true);

        // NEW TILES
        setup(42, "black", true);
        setup(43, "floor01", false);
        setup(44, "table01", true);
        setup(45, "stairsdown", false);
        setup(46, "stairsup", false);
    }

    public void setup(int index, String imageName, boolean collision) {

        UtilityTool uTool = new UtilityTool();

        // "black" has no file: generate a solid black tile
        if (imageName.equals("black")) {
            tile[index] = new Tile();
            BufferedImage img = new BufferedImage(gp.tileSize, gp.tileSize, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = img.createGraphics();
            g2.setColor(Color.black);
            g2.fillRect(0, 0, gp.tileSize, gp.tileSize);
            g2.dispose();
            tile[index].image = img;
            tile[index].collision = collision;
            return;
        }

        try {
            tile[index] = new Tile();
            tile[index].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/" + imageName + ".png"));
            tile[index].image = uTool.scaleImage(tile[index].image, gp.tileSize, gp.tileSize);
            tile[index].collision = collision;
        } catch (IOException | NullPointerException e) {
            e.printStackTrace();
        }
    }

    public void loadMap(String filePath, int map) {

        try (InputStream is = getClass().getResourceAsStream(filePath);
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {

            int col = 0;
            int row = 0;

            while (col < gp.maxWorldCol && row < gp.maxWorldRow) {

                String line = br.readLine();

                if (line == null) {
                    break;
                }

                // Quita \r de CRLF y espacios sobrantes al final
                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                String numbers[] = line.split("\\s+");

                while (col < gp.maxWorldCol && col < numbers.length) {
                    int num = Integer.parseInt(numbers[col]);

                    if (row < gp.maxWorldRow) {
                        mapTileNum[map][col][row] = num;
                    }
                    col++;
                }

                // Siguiente renglon
                col = 0;
                row++;
            }

        } catch (IOException | NullPointerException e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2) {
        int worldCol = 0;
        int worldRow = 0;

        while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {

            int tileNum = mapTileNum[gp.currentMap][worldCol][worldRow];

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;

            if (worldX + gp.tileSize * 2 > gp.player.worldX - gp.player.screenX &&
                worldX - gp.tileSize * 2 < gp.player.worldX + gp.player.screenX &&
                worldY + gp.tileSize * 2 > gp.player.worldY - gp.player.screenY &&
                worldY - gp.tileSize * 2 < gp.player.worldY + gp.player.screenY) {

                if (tileNum >= 0 && tileNum < tile.length && tile[tileNum] != null) {
                    g2.drawImage(tile[tileNum].image, screenX, screenY, null);
                }
            }

            worldCol++;

            if (worldCol == gp.maxWorldCol) {
                worldCol = 0;
                worldRow++;
            }
        }
    }
}
