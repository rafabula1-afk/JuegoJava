package monster;

import main.GamePanel;

public class MON_RedSlime extends MON_Slime {

    public MON_RedSlime(GamePanel gp) {
        super(gp);

        name = "Red Slime";
        maxLife = 8;
        life = maxLife;
        attack = 3;
        defense = 0;
        speed = 2;
        defaultSpeed = 2;
        exp = 4;
        shootChance = 40;

        getImage();
    }

    public void getImage() {

        down1 = setup("res/monsters/redslime_down_1", gp.tileSize, gp.tileSize);
        down2 = setup("res/monsters/redslime_down_2", gp.tileSize, gp.tileSize);
        up1 = setup("res/monsters/redslime_down_1", gp.tileSize, gp.tileSize);
        up2 = setup("res/monsters/redslime_down_2", gp.tileSize, gp.tileSize);
        left1 = setup("res/monsters/redslime_down_1", gp.tileSize, gp.tileSize);
        left2 = setup("res/monsters/redslime_down_2", gp.tileSize, gp.tileSize);
        right1 = setup("res/monsters/redslime_down_1", gp.tileSize, gp.tileSize);
        right2 = setup("res/monsters/redslime_down_2", gp.tileSize, gp.tileSize);
    }

    @Override
    public void setAction() {
        slimeAI();
    }
}
