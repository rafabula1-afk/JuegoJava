package monster;

import java.awt.Graphics2D;
import java.util.Random;

import entity.Entity;
import main.GamePanel;
import object.OBJ_Coin_Bronze;
import object.OBJ_Heart;
import object.OBJ_Potion_Red;
import projectile.PROJ_Rock;

/**
 * Common behaviour for slimes. Slimes are the only enemies that throw rocks.
 */
public abstract class MON_Slime extends Entity {

    int projectileCounter = 0;
    int shootChance = 25;

    public MON_Slime(GamePanel gp) {
        super(gp);
        type = type_monster;
        direction = "down";
        defaultSpeed = 1;
        speed = 1;
        maxLife = 4;
        life = maxLife;
        attack = 2;
        defense = 0;
        knockBackPower = 2;

        solidArea.x = 6;
        solidArea.y = 20;
        solidArea.width = 36;
        solidArea.height = 26;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }

    @Override
    public void dyingAnimation(Graphics2D g2) {
        changeAlpha(g2, 1f);
        drawing = false;
        dying = false;
        alive = false;
    }

    protected void slimeAI() {

        moveTowardPlayer(90);
        checkStartChasingOrNot(gp.player, 9, 35);
        checkStopChasingOrNot(gp.player, 13, 200);

        if (onPath == true) {
            searchPath(getGoalCol(gp.player), getGoalRow(gp.player));
        }
        else {
            getRandomDirection(120);
        }

        checkAttackOrNot(80, gp.tileSize + 8, gp.tileSize + 8);

        projectileCounter++;
        if (projectileCounter > 100) {
            if (getTileDistance(gp.player) < 10 && inCamera() == true
                    && new Random().nextInt(100) < shootChance) {
                shootProjectile();
            }
            projectileCounter = 0;
        }
    }

    protected void shootProjectile() {

        for (int i = 0; i < gp.projectile[gp.currentMap].length; i++) {
            if (gp.projectile[gp.currentMap][i] == null) {

                PROJ_Rock rock = new PROJ_Rock(gp);

                int dx = gp.player.getCenterX() - getCenterX();
                int dy = gp.player.getCenterY() - getCenterY();

                if (Math.abs(dx) > Math.abs(dy)) {
                    rock.direction = (dx > 0) ? "right" : "left";
                }
                else {
                    rock.direction = (dy > 0) ? "down" : "up";
                }

                rock.set(getCenterX() - 16, getCenterY() - 16, rock.direction, true, this);
                rock.attack = this.attack;
                rock.knockBackPower = 1;
                gp.projectile[gp.currentMap][i] = rock;
                return;
            }
        }
    }

    @Override
    public void checkDrop() {

        int i = new Random().nextInt(100);

        if (i < 65) {
            dropItem(new OBJ_Coin_Bronze(gp));
        }
        else if (i < 85) {
            dropItem(new OBJ_Potion_Red(gp));
        }
        else if (i < 95) {
            dropItem(new OBJ_Heart(gp));
        }
    }
}