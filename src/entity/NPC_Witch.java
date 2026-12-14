package entity;

import main.GamePanel;

public class NPC_Witch extends Entity {

    public static final int KEY_PRICE = 5;

    public NPC_Witch(GamePanel gp) {
        super(gp);

        type = type_npc;
        name = "Witch";
        direction = "down";
        speed = 0;
        defaultSpeed = 0;

        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
    }

    public void getImage() {

        down1 = setup("res/npc/Witch1", gp.tileSize, gp.tileSize);
        down2 = setup("res/npc/Witch2", gp.tileSize, gp.tileSize);
        up1 = down1;
        up2 = down2;
        left1 = down1;
        left2 = down2;
        right1 = down1;
        right2 = down2;
    }

    @Override
    public void speak() {

        if (dialogueIndex == 0) {
            updateDialogue();
        }

        super.speak();
    }

    private void updateDialogue() {

        if (gp.player.bossKeySold == true) {
            dialogues[0] = "I have already given you the boss key.\nThe sealed door is to the east.\nBeware the Skeleton Lord.";
            dialogues[1] = "Only a brave knight may\nstand before him.";
        }
        else if (gp.player.keys > 0) {
            dialogues[0] = "You already carry a key.\nThe sealed door of the Skeleton Lord\nis to the east.";
            dialogues[1] = "Beware the Skeleton Lord.\nOnly a brave knight may\nstand before him.";
        }
        else if (gp.player.coin >= KEY_PRICE) {
            gp.player.coin -= KEY_PRICE;
            gp.player.keys++;
            gp.player.bossKeySold = true;
            gp.playSE(2);

            dialogues[0] = "I see you gathered " + KEY_PRICE + " copper coins.\nHere is the key to the Skeleton Lord's\nsealed door. Take it, and be careful.";
            dialogues[1] = "The sealed door is to the east.\nOpen it with the key and\nface your destiny.";
        }
        else {
            dialogues[0] = "You want the boss key?\nIt costs " + KEY_PRICE + " copper coins.\nYou only have " + gp.player.coin + ".";
            dialogues[1] = "The slimes in this dungeon\nstill drop copper coins.\nGather " + KEY_PRICE + " and return.";
        }
    }

    @Override
    public void setAction() {
        // She stands behind her table and looks around.
        getRandomDirection(300);
        speed = 0;
    }
}
