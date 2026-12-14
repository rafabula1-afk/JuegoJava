package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Potion_Red extends Entity {

    public static final String objName = "Red Potion";

    public OBJ_Potion_Red(GamePanel gp) {
        super(gp);

        name = objName;
        type = type_consumable;
        direction = "down";
        value = 3;
        collision = false;
        stackable = true;
        down1 = setup("res/objects/potion_red", gp.tileSize, gp.tileSize);
        image = down1;
        description = "Red Potion\nRestores 3 half-hearts.\nOpen the inventory (C)\nand press ENTER to drink.";
    }

    @Override
    public boolean use(Entity entity) {

        if (gp.player.life >= gp.player.maxLife) {
            gp.ui.currentDialogue = "Your life is already full.";
            gp.gameState = gp.dialogueState;
            return false;
        }

        gp.player.life += value;
        if (gp.player.life > gp.player.maxLife) {
            gp.player.life = gp.player.maxLife;
        }
        gp.playSE(2);
        gp.ui.currentDialogue = "You drink the Red Potion!\nYour life has been restored.";
        gp.gameState = gp.dialogueState;
        return true;
    }
}
