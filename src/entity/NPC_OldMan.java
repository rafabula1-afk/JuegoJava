package entity;

import main.GamePanel;

public class NPC_OldMan extends Entity {

    public NPC_OldMan(GamePanel gp) {
        super(gp);

        type = type_npc;
        name = "Old Man";
        direction = "down";
        speed = 1;
        defaultSpeed = 1;

        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
        setDialogue();
    }

    public void getImage() {

        up1 = setup("res/npc/OldManUp1", gp.tileSize, gp.tileSize);
        up2 = setup("res/npc/OldManUp2", gp.tileSize, gp.tileSize);
        down1 = setup("res/npc/OldManDown1", gp.tileSize, gp.tileSize);
        down2 = setup("res/npc/OldManDown2", gp.tileSize, gp.tileSize);
        left1 = setup("res/npc/OldManLeft1", gp.tileSize, gp.tileSize);
        left2 = setup("res/npc/OldManLeft2", gp.tileSize, gp.tileSize);
        right1 = setup("res/npc/OldManRight1", gp.tileSize, gp.tileSize);
        right2 = setup("res/npc/OldManRight2", gp.tileSize, gp.tileSize);
    }

    public void setDialogue() {

        dialogues[0] = "Welcome, brave boy!\nThis land is in danger.";
        dialogues[1] = "The legendary FullKnight armor\nrests in a chest inside the hut\nto the north-east. Open it.";
        dialogues[2] = "The dungeon lies to the south-west.\nThe witch now lives in its southern\nroom. She sells the boss key.";
        dialogues[3] = "Find the witch, buy the Boss Key\nand face the Skeleton Lord.\nGood luck!";
    }

    @Override
    public void setAction() {
        // The old man stays near the spawn as a guide.
        getRandomDirection(240);
    }
}
