package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Door extends Entity {

    public static final String objName = "Door";

    public String lockedMessage = "The door is locked.\nYou need a key.";

    public OBJ_Door(GamePanel gp) {
        super(gp);

        name = objName;
        type = type_obstacle;
        direction = "down";
        collision = true;
        solidArea.x = 0;
        solidArea.y = 16;
        solidArea.width = 48;
        solidArea.height = 32;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        down1 = setup("res/objects/door", gp.tileSize, gp.tileSize);
        image = down1;
    }

    @Override
    public void interact(Entity user) {

        if (opened == true) {
            return;
        }

        if (gp.player.keys > 0) {
            gp.player.keys--;
            opened = true;
            gp.playSE(3);
            gp.ui.currentDialogue = "You use a key.\nThe lock clicks open!";
        }
        else {
            gp.playSE(8);
            gp.ui.currentDialogue = lockedMessage;
        }

        gp.gameState = gp.dialogueState;
    }
}
