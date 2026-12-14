package monster;

import main.GamePanel;

public class MON_GreenSlime extends MON_Slime {

    public MON_GreenSlime(GamePanel gp) {
        super(gp);

        name = "Green Slime";
        maxLife = 4;
        life = maxLife;
        attack = 2;
        defense = 0;
        speed = 1;
        defaultSpeed = 1;
        exp = 2;
        shootChance = 20;

        getImage();
    }

    public void getImage() {

        down1 = setup("res/monsters/greenslime_down_1", gp.tileSize, gp.tileSize);
        down2 = setup("res/monsters/greenslime_down_2", gp.tileSize, gp.tileSize);
        up1 = setup("res/monsters/greenslime_down_1", gp.tileSize, gp.tileSize);
        up2 = setup("res/monsters/greenslime_down_2", gp.tileSize, gp.tileSize);
        left1 = setup("res/monsters/greenslime_down_1", gp.tileSize, gp.tileSize);
        left2 = setup("res/monsters/greenslime_down_2", gp.tileSize, gp.tileSize);
        right1 = setup("res/monsters/greenslime_down_1", gp.tileSize, gp.tileSize);
        right2 = setup("res/monsters/greenslime_down_2", gp.tileSize, gp.tileSize);
    }

    @Override
    public void setAction() {
        slimeAI();
    }

    @Override
    public void dyingAnimation(java.awt.Graphics2D g2) {
        changeAlpha(g2, 1f);
        dying = false;
        alive = false;
    }
}
