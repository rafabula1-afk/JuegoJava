package projectile;

import entity.Projectile;
import main.GamePanel;

public class PROJ_Rock extends Projectile {

    public PROJ_Rock(GamePanel gp) {
        super(gp);

        name = "Rock";
        speed = 8;
        attack = 2;
        maxLife = 1;
        life = maxLife;
        alive = false;
        knockBackPower = 1;

        solidArea = new java.awt.Rectangle();
        solidArea.x = 8;
        solidArea.y = 8;
        solidArea.width = 16;
        solidArea.height = 16;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        down1 = setup("res/projectile/rock_down_1", gp.tileSize / 2 + 8, gp.tileSize / 2 + 8);
        image = down1;
    }
}
