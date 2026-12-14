package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Heart extends Entity {

    public static final String objName = "Heart";

    public OBJ_Heart(GamePanel gp) {
        super(gp);

        name = objName;
        type = type_pickupOnly;
        direction = "down";
        value = 2;
        collision = false;

        image = setup("res/objects/heart_full", gp.tileSize, gp.tileSize);
        image2 = setup("res/objects/heart_half", gp.tileSize, gp.tileSize);
        image3 = setup("res/objects/heart_blank", gp.tileSize, gp.tileSize);

        down1 = image;
        description = "Heart\nRestores a little life.";
    }

    @Override
    public boolean use(Entity entity) {
        gp.player.life += value;
        if (gp.player.life > gp.player.maxLife) {
            gp.player.life = gp.player.maxLife;
        }
        gp.playSE(2);
        return true;
    }
}
