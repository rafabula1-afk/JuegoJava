package monster;

import entity.Entity;
import main.GamePanel;
import object.OBJ_Heart;

public class MON_SkeletonLord extends Entity {

    boolean phase2 = false;

    public MON_SkeletonLord(GamePanel gp) {
        super(gp);

        type = type_monster;
        name = "Skeleton Lord";
        direction = "down";
        speed = 1;
        defaultSpeed = 1;
        maxLife = 40;
        life = maxLife;
        attack = 4;
        defense = 1;
        knockBackPower = 0;
        exp = 50;
        boss = true;

        solidArea.x = 20;
        solidArea.y = 36;
        solidArea.width = 56;
        solidArea.height = 44;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        attackArea.width = 48;
        attackArea.height = 48;
        motion1_duration = 10;
        motion2_duration = 35;

        getImage();
    }

    public void getImage() {

        int size = gp.tileSize * 2;

        up1 = setup("res/monsters/skeletonlord_up_1", size, size);
        up2 = setup("res/monsters/skeletonlord_up_2", size, size);
        down1 = setup("res/monsters/skeletonlord_down_1", size, size);
        down2 = setup("res/monsters/skeletonlord_down_2", size, size);
        left1 = setup("res/monsters/skeletonlord_left_1", size, size);
        left2 = setup("res/monsters/skeletonlord_left_2", size, size);
        right1 = setup("res/monsters/skeletonlord_right_1", size, size);
        right2 = setup("res/monsters/skeletonlord_right_2", size, size);

        attackUp1 = setup("res/monsters/skeletonlord_attack_up_1", size, size * 2);
        attackUp2 = setup("res/monsters/skeletonlord_attack_up_2", size, size * 2);
        attackDown1 = setup("res/monsters/skeletonlord_attack_down_1", size, size * 2);
        attackDown2 = setup("res/monsters/skeletonlord_attack_down_2", size, size * 2);
        attackLeft1 = setup("res/monsters/skeletonlord_attack_left_1", size * 2, size);
        attackLeft2 = setup("res/monsters/skeletonlord_attack_left_2", size * 2, size);
        attackRight1 = setup("res/monsters/skeletonlord_attack_right_1", size * 2, size);
        attackRight2 = setup("res/monsters/skeletonlord_attack_right_2", size * 2, size);
    }

    public void getPhase2Image() {

        int size = gp.tileSize * 2;

        up1 = setup("res/monsters/skeletonlord_phase2_up_1", size, size);
        up2 = setup("res/monsters/skeletonlord_phase2_up_2", size, size);
        down1 = setup("res/monsters/skeletonlord_phase2_down_1", size, size);
        down2 = setup("res/monsters/skeletonlord_phase2_down_2", size, size);
        left1 = setup("res/monsters/skeletonlord_phase2_left_1", size, size);
        left2 = setup("res/monsters/skeletonlord_phase2_left_2", size, size);
        right1 = setup("res/monsters/skeletonlord_phase2_right_1", size, size);
        right2 = setup("res/monsters/skeletonlord_phase2_right_2", size, size);

        attackUp1 = setup("res/monsters/skeletonlord_phase2_attack_up_1", size, size * 2);
        attackUp2 = setup("res/monsters/skeletonlord_phase2_attack_up_2", size, size * 2);
        attackDown1 = setup("res/monsters/skeletonlord_attack_down_1", size, size * 2);
        attackDown2 = setup("res/monsters/skeletonlord_phase2_attack_down_2", size, size * 2);
        attackLeft1 = setup("res/monsters/skeletonlord_phase2_attack_left_1", size * 2, size);
        attackLeft2 = setup("res/monsters/skeletonlord_phase2_attack_left_2", size * 2, size);
        attackRight1 = setup("res/monsters/skeletonlord_phase2_attack_right_1", size * 2, size);
        attackRight2 = setup("res/monsters/skeletonlord_phase2_attack_right_2", size * 2, size);
    }

    @Override
    public void setAction() {

        if (phase2 == false && life <= maxLife / 2) {
            phase2 = true;
            getPhase2Image();
            speed = 2;
            defaultSpeed = 2;
            attack = 5;
            gp.playSE(2);
        }

        if (getTileDistance(gp.player) < 30) {
            onPath = true;
        }

        if (onPath == true) {
            searchPath(getGoalCol(gp.player), getGoalRow(gp.player));
        }
        else {
            getRandomDirection(60);
        }

        checkAttackOrNot(35, gp.tileSize * 2, gp.tileSize * 2);
    }

    @Override
    public void checkDrop() {

        gp.playSE(4);
        dropItem(new OBJ_Heart(gp));
    }
}