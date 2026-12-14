package main;

import entity.NPC_OldMan;
import entity.NPC_Witch;
import monster.MON_Bat;
import monster.MON_GreenSlime;
import monster.MON_Orc;
import monster.MON_RedSlime;
import monster.MON_SkeletonLord;
import object.OBJ_Chest;
import object.OBJ_Coin_Bronze;
import object.OBJ_Door;
import object.OBJ_FullKnight;
import object.OBJ_Potion_Red;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }

    public void setObject() {

        int map = gp.mapOutside;

        // A little treasure inside the cave
        gp.obj[map][0] = new OBJ_Coin_Bronze(gp);
        gp.obj[map][0].worldX = gp.tileSize * 9;
        gp.obj[map][0].worldY = gp.tileSize * 10;

        gp.obj[map][1] = new OBJ_Coin_Bronze(gp);
        gp.obj[map][1].worldX = gp.tileSize * 11;
        gp.obj[map][1].worldY = gp.tileSize * 10;

        gp.obj[map][2] = new OBJ_Potion_Red(gp);
        gp.obj[map][2].worldX = gp.tileSize * 10;
        gp.obj[map][2].worldY = gp.tileSize * 11;

        // A few guaranteed coins along the roads, so the boss key is always affordable
        gp.obj[map][3] = new OBJ_Coin_Bronze(gp);
        gp.obj[map][3].worldX = gp.tileSize * 26;
        gp.obj[map][3].worldY = gp.tileSize * 22;

        gp.obj[map][4] = new OBJ_Coin_Bronze(gp);
        gp.obj[map][4].worldX = gp.tileSize * 14;
        gp.obj[map][4].worldY = gp.tileSize * 21;

        gp.obj[map][5] = new OBJ_Coin_Bronze(gp);
        gp.obj[map][5].worldX = gp.tileSize * 38;
        gp.obj[map][5].worldY = gp.tileSize * 21;

        // ------------------------------------------------------------------
        // Hut: the chest room now lives here (it gives the FullKnight armor).
        // ------------------------------------------------------------------
        map = gp.mapWitchHut;

        OBJ_Chest hutChest = new OBJ_Chest(gp);
        hutChest.setLoot(new OBJ_FullKnight(gp));
        gp.obj[map][0] = hutChest;
        gp.obj[map][0].worldX = gp.tileSize * 25;
        gp.obj[map][0].worldY = gp.tileSize * 10;

        // ------------------------------------------------------------------
        // Dungeon: the witch's room now lives in the old chest room.
        // ------------------------------------------------------------------
        map = gp.mapDungeon;

        OBJ_Door bossDoor = new OBJ_Door(gp);
        bossDoor.lockedMessage = "The seal of the Skeleton Lord\nis too strong. The witch of this\nroom sells the key you need.";
        gp.obj[map][0] = bossDoor;
        gp.obj[map][0].worldX = gp.tileSize * 43;
        gp.obj[map][0].worldY = gp.tileSize * 27;

        // A potion in the witch's room, to help before the boss
        gp.obj[map][1] = new OBJ_Potion_Red(gp);
        gp.obj[map][1].worldX = gp.tileSize * 30;
        gp.obj[map][1].worldY = gp.tileSize * 26;
    }

    public void setNPC() {

        // Old man near the spawn, as a guide
        gp.npc[gp.mapOutside][0] = new NPC_OldMan(gp);
        gp.npc[gp.mapOutside][0].worldX = gp.tileSize * 21;
        gp.npc[gp.mapOutside][0].worldY = gp.tileSize * 21;

        // Witch inside her room, now located in the dungeon
        gp.npc[gp.mapDungeon][0] = new NPC_Witch(gp);
        gp.npc[gp.mapDungeon][0].worldX = gp.tileSize * 24;
        gp.npc[gp.mapDungeon][0].worldY = gp.tileSize * 25;
    }

    public void setMonster() {

        // ------------------------------------------------------------------
        // Outside: slimes only, so the player can gather copper coins
        // ------------------------------------------------------------------
        int map = gp.mapOutside;
        int i = 0;

        int spots[][] = {
            {14, 21}, {30, 21}, {9, 25},
            {14, 26}, {38, 26}
        };

        for (int n = 0; n < spots.length; n++) {
            gp.monster[map][i] = new MON_GreenSlime(gp);
            gp.monster[map][i].worldX = gp.tileSize * spots[n][0];
            gp.monster[map][i].worldY = gp.tileSize * spots[n][1];
            i++;
        }

        gp.monster[map][i] = new MON_RedSlime(gp);
        gp.monster[map][i].worldX = gp.tileSize * 34;
        gp.monster[map][i].worldY = gp.tileSize * 21;
        i++;

        // ------------------------------------------------------------------
        // Dungeon
        // ------------------------------------------------------------------
        map = gp.mapDungeon;
        i = 0;

        // Entry room
        gp.monster[map][i] = new MON_GreenSlime(gp);
        gp.monster[map][i].worldX = gp.tileSize * 9;
        gp.monster[map][i].worldY = gp.tileSize * 7;
        i++;

        // Central room
        gp.monster[map][i] = new MON_RedSlime(gp);
        gp.monster[map][i].worldX = gp.tileSize * 29;
        gp.monster[map][i].worldY = gp.tileSize * 11;
        i++;

        gp.monster[map][i] = new MON_Bat(gp);
        gp.monster[map][i].worldX = gp.tileSize * 26;
        gp.monster[map][i].worldY = gp.tileSize * 4;
        i++;

        // West room
        gp.monster[map][i] = new MON_Orc(gp);
        gp.monster[map][i].worldX = gp.tileSize * 8;
        gp.monster[map][i].worldY = gp.tileSize * 26;
        i++;

        gp.monster[map][i] = new MON_GreenSlime(gp);
        gp.monster[map][i].worldX = gp.tileSize * 6;
        gp.monster[map][i].worldY = gp.tileSize * 29;
        i++;

        gp.monster[map][i] = new MON_Bat(gp);
        gp.monster[map][i].worldX = gp.tileSize * 9;
        gp.monster[map][i].worldY = gp.tileSize * 24;
        i++;

        // Rest of dungeon patrols
        gp.monster[map][i] = new MON_Orc(gp);
        gp.monster[map][i].worldX = gp.tileSize * 6;
        gp.monster[map][i].worldY = gp.tileSize * 26;
        i++;

        gp.monster[map][i] = new MON_Bat(gp);
        gp.monster[map][i].worldX = gp.tileSize * 6;
        gp.monster[map][i].worldY = gp.tileSize * 9;
        i++;

        // East antechamber, after the locked door
        gp.monster[map][i] = new MON_Orc(gp);
        gp.monster[map][i].worldX = gp.tileSize * 45;
        gp.monster[map][i].worldY = gp.tileSize * 25;
        i++;

        gp.monster[map][i] = new MON_Bat(gp);
        gp.monster[map][i].worldX = gp.tileSize * 45;
        gp.monster[map][i].worldY = gp.tileSize * 30;
        i++;

        // ------------------------------------------------------------------
        // Boss room
        // ------------------------------------------------------------------
        map = gp.mapBossRoom;

        gp.monster[map][0] = new MON_SkeletonLord(gp);
        gp.monster[map][0].worldX = gp.tileSize * 23;
        gp.monster[map][0].worldY = gp.tileSize * 9;
    }
}