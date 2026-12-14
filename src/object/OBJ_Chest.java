package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Chest extends Entity {

    public static final String objName = "Chest";

    public OBJ_Chest(GamePanel gp) {
        super(gp);

        name = objName;
        type = type_obstacle;
        direction = "down";
        collision = true;
        solidArea.x = 4;
        solidArea.y = 16;
        solidArea.width = 40;
        solidArea.height = 32;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        down1 = setup("res/objects/chest", gp.tileSize, gp.tileSize);
        image = down1;
    }

    @Override
    public void interact(Entity user) {

        if (opened == true) {
            gp.ui.currentDialogue = "The chest is empty.";
            gp.gameState = gp.dialogueState;
            return;
        }

        opened = true;
        gp.playSE(3);

        if (loot == null) {
            gp.ui.currentDialogue = "The chest is empty.";
        }
        else if ("FullKnight".equals(loot.name)) {
            gp.player.hasFullKnight = true;
            gp.player.getArmorImage();
            gp.player.canObtainItem(loot);
            gp.ui.currentDialogue = "You open the chest and find the\nFullKnight armor!\nNow you can attack with ENTER.";
        }
        else if (loot.type == type_pickupOnly) {
            loot.use(gp.player);
            gp.ui.currentDialogue = "You open the chest and find\na " + loot.name + "!";
        }
        else if (gp.player.canObtainItem(loot)) {
            gp.ui.currentDialogue = "You open the chest and find\na " + loot.name + "!";
        }
        else {
            gp.ui.currentDialogue = "You found a " + loot.name + ",\nbut your inventory is full.";
        }

        gp.gameState = gp.dialogueState;
    }
}
