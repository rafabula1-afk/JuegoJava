package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_FullKnight extends Entity {

    public static final String objName = "FullKnight";

    public OBJ_FullKnight(GamePanel gp) {
        super(gp);

        name = objName;
        type = type_armor;
        direction = "down";
        down1 = setup("res/objects/FullKnight", gp.tileSize, gp.tileSize);
        image = down1;
        collision = false;
        description = "FullKnight Armor\nThe legendary armor of\nthe blue knight.\nIt allows you to attack\nwith ENTER.";
    }
}
