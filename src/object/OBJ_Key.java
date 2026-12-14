package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Key extends Entity {

    public static final String objName = "Key";

    public OBJ_Key(GamePanel gp) {
        super(gp);

        name = objName;
        type = type_pickupOnly;
        direction = "down";
        value = 1;
        collision = false;
        down1 = setup("res/objects/key", gp.tileSize, gp.tileSize);
        image = down1;
        description = "Key\nOpens one locked door.";
    }

    @Override
    public boolean use(Entity entity) {
        gp.player.keys += value;
        gp.playSE(2);
        return true;
    }
}
