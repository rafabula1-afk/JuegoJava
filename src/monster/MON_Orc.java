package monster;

import entity.Entity;
import main.GamePanel;

public class MON_Orc extends Entity {

    public MON_Orc(GamePanel gp) {
        super(gp);

        type = type_monster;
        name = "Orc";
        direction = "down";
        speed = 1;
        defaultSpeed = 1;
        maxLife = 10;
        life = maxLife;
        attack = 3;
        defense = 1;
        knockBackPower = 3;
        exp = 6;

        solidArea.x = 4;
        solidArea.y = 18;
        solidArea.width = 40;
        solidArea.height = 28;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        attackArea.width = 48;
        attackArea.height = 48;
        motion1_duration = 15;
        motion2_duration = 40;

        getImage();
    }

    public void getImage() {

        up1 = setup("res/monsters/orc_up_1", gp.tileSize, gp.tileSize);
        up2 = setup("res/monsters/orc_up_2", gp.tileSize, gp.tileSize);
        down1 = setup("res/monsters/orc_down_1", gp.tileSize, gp.tileSize);
        down2 = setup("res/monsters/orc_down_2", gp.tileSize, gp.tileSize);
        left1 = setup("res/monsters/orc_left_1", gp.tileSize, gp.tileSize);
        left2 = setup("res/monsters/orc_left_2", gp.tileSize, gp.tileSize);
        right1 = setup("res/monsters/orc_right_1", gp.tileSize, gp.tileSize);
        right2 = setup("res/monsters/orc_right_2", gp.tileSize, gp.tileSize);

        attackUp1 = setup("res/monsters/orc_attack_up_1", gp.tileSize, gp.tileSize * 2);
        attackUp2 = setup("res/monsters/orc_attack_up_2", gp.tileSize, gp.tileSize * 2);
        attackDown1 = setup("res/monsters/orc_attack_down_1", gp.tileSize, gp.tileSize * 2);
        attackDown2 = setup("res/monsters/orc_attack_down_2", gp.tileSize, gp.tileSize * 2);
        attackLeft1 = setup("res/monsters/orc_attack_left_1", gp.tileSize * 2, gp.tileSize);
        attackLeft2 = setup("res/monsters/orc_attack_left_2", gp.tileSize * 2, gp.tileSize);
        attackRight1 = setup("res/monsters/orc_attack_right_1", gp.tileSize * 2, gp.tileSize);
        attackRight2 = setup("res/monsters/orc_attack_right_2", gp.tileSize * 2, gp.tileSize);
    }

    @Override
    public void setAction() {

        checkStartChasingOrNot(gp.player, 8, 30);
        checkStopChasingOrNot(gp.player, 12, 200);

        if (onPath == true) {
            searchPath(getGoalCol(gp.player), getGoalRow(gp.player));
        }
        else {
            getRandomDirection(120);
        }

        checkAttackOrNot(50, gp.tileSize * 2, gp.tileSize * 2);
    }
}