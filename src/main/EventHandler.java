package main;

public class EventHandler {

    GamePanel gp;
    EventRect eventRect[][][];

    int previousEventX, previousEventY;
    boolean canTouchEvent = true;

    public EventHandler(GamePanel gp) {
        this.gp = gp;

        eventRect = new EventRect[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];

        for (int map = 0; map < gp.maxMap; map++) {
            int col = 0;
            int row = 0;
            while (col < gp.maxWorldCol && row < gp.maxWorldRow) {
                eventRect[map][col][row] = new EventRect();
                eventRect[map][col][row].x = 23;
                eventRect[map][col][row].y = 23;
                eventRect[map][col][row].width = 2;
                eventRect[map][col][row].height = 2;
                eventRect[map][col][row].eventRectDefaultX = eventRect[map][col][row].x;
                eventRect[map][col][row].eventRectDefaultY = eventRect[map][col][row].y;

                col++;
                if (col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                }
            }
        }
    }

    public void checkEvent() {

        // Distance from the last event that was triggered
        int xDistance = Math.abs(gp.player.worldX - previousEventX);
        int yDistance = Math.abs(gp.player.worldY - previousEventY);
        int distance = Math.max(xDistance, yDistance);
        if (distance >= gp.tileSize) {
            canTouchEvent = true;
        }

        if (canTouchEvent == true) {

            if (gp.currentMap == gp.mapOutside) {

                // Entrance to the witch hut
                if (hit(32, 11, "any") == true) {
                    changeMap(gp.mapWitchHut, 25, 15, gp.areaWitchHut, 15);
                }

                // Stairs of the dungeon temple
                else if (hit(11, 32, "any") == true) {
                    changeMap(gp.mapDungeon, 7, 7, gp.areaDungeon, 13);
                }
            }

            else if (gp.currentMap == gp.mapWitchHut) {

                // Exit of the witch hut
                if (hit(25, 17, "any") == true) {
                    changeMap(gp.mapOutside, 33, 11, gp.areaOutside, 0);
                }
            }

            else if (gp.currentMap == gp.mapDungeon) {

                // Stairs back to the surface
                if (hit(7, 5, "any") == true) {
                    changeMap(gp.mapOutside, 11, 29, gp.areaOutside, 0);
                }

                // Stairs to the boss room (behind the locked door)
                else if (hit(46, 28, "any") == true) {
                    changeMap(gp.mapBossRoom, 24, 23, gp.areaBossRoom, 14);
                }
            }

            else if (gp.currentMap == gp.mapBossRoom) {

                // Stairs back to the dungeon
                if (hit(24, 25, "any") == true) {
                    changeMap(gp.mapDungeon, 44, 26, gp.areaDungeon, 13);
                }
            }
        }
    }

    public void changeMap(int map, int col, int row, int area, int musicIndex) {

        gp.currentMap = map;
        gp.currentArea = area;
        gp.nextArea = area;

        gp.player.worldX = gp.tileSize * col;
        gp.player.worldY = gp.tileSize * row;
        gp.player.solidArea.x = gp.player.solidAreaDefaultX;
        gp.player.solidArea.y = gp.player.solidAreaDefaultY;
        gp.player.direction = "down";

        // Avoid triggering the arrival event straight away
        previousEventX = gp.player.worldX;
        previousEventY = gp.player.worldY;
        canTouchEvent = false;

        gp.stopMusic();
        gp.playMusic(musicIndex);
        gp.playSE(9);
    }

    public boolean hit(int col, int row, String reqDirection) {

        boolean hit = false;

        // World position of the player's solid area
        gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
        gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;

        // World position of the event rectangle of the requested tile
        EventRect e = eventRect[gp.currentMap][col][row];
        e.x = col * gp.tileSize + e.x;
        e.y = row * gp.tileSize + e.y;

        if (gp.player.solidArea.intersects(e) && e.eventDone == false) {
            if (gp.player.direction.contentEquals(reqDirection) || reqDirection.contentEquals("any")) {
                hit = true;

                previousEventX = gp.player.worldX;
                previousEventY = gp.player.worldY;
            }
        }

        // Restore relative coordinates
        gp.player.solidArea.x = gp.player.solidAreaDefaultX;
        gp.player.solidArea.y = gp.player.solidAreaDefaultY;
        e.x = e.eventRectDefaultX;
        e.y = e.eventRectDefaultY;

        return hit;
    }
}
