package monster;

import entity.Entity;
import main.GamePanel;

public class MON_Bat extends Entity {

    public MON_Bat(GamePanel gp) {
        super(gp);

        type = type_monster;
        name = "Bat";
        direction = "down";
        speed = 3;
        defaultSpeed = 3;
        maxLife = 3;
        life = maxLife;
        attack = 2;
        defense = 0;
        knockBackPower = 1;
        exp = 3;

        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
    }

    public void getImage() {

        down1 = setup("res/monsters/bat_down_1", gp.tileSize, gp.tileSize);
        down2 = setup("res/monsters/bat_down_2", gp.tileSize, gp.tileSize);
        up1 = setup("res/monsters/bat_down_1", gp.tileSize, gp.tileSize);
        up2 = setup("res/monsters/bat_down_2", gp.tileSize, gp.tileSize);
        left1 = setup("res/monsters/bat_down_1", gp.tileSize, gp.tileSize);
        left2 = setup("res/monsters/bat_down_2", gp.tileSize, gp.tileSize);
        right1 = setup("res/monsters/bat_down_1", gp.tileSize, gp.tileSize);
        right2 = setup("res/monsters/bat_down_2", gp.tileSize, gp.tileSize);
    }

    @Override
    public void setAction() {

        checkStartChasingOrNot(gp.player, 7, 25);
        checkStopChasingOrNot(gp.player, 11, 200);

        if (onPath == true) {
            searchPath(getGoalCol(gp.player), getGoalRow(gp.player));
        }
        else {
            getRandomDirection(40);
        }

        checkAttackOrNot(90, gp.tileSize, gp.tileSize);
    }
}
