package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Coin_Bronze extends Entity {

    public static final String objName = "Bronze Coin";

    public OBJ_Coin_Bronze(GamePanel gp) {
        super(gp);

        name = objName;
        type = type_pickupOnly;
        direction = "down";
        value = 1;
        collision = false;
        down1 = setup("res/objects/coin_bronze", gp.tileSize, gp.tileSize);
        image = down1;
        description = "Bronze Coin\nA shiny copper coin.";
    }

    @Override
    public boolean use(Entity entity) {
        gp.player.coin += value;
        gp.playSE(1);
        return true;
    }
}
