package entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.UtilityTool;

public class Entity {

    protected GamePanel gp;

    // Entity types
    public final int type_player = 0;
    public final int type_npc = 1;
    public final int type_monster = 2;
    public final int type_projectile = 3;
    public final int type_consumable = 6;
    public final int type_pickupOnly = 7;
    public final int type_obstacle = 8;
    public final int type_armor = 9;

    public int worldX, worldY;
    public int speed;
    public int defaultSpeed;

    public int maxLife;
    public int life;
    public int attack;
    public int defense;
    public int exp;
    public int value;
    public int knockBackPower = 0;

    public boolean invincible = false;
    public int invincibleCounter = 0;
    public boolean transparent = false;

    public boolean alive = true;
    public boolean dying = false;
    public int dyingCounter = 0;

    public boolean hpBarOn = false;
    public int hpBarCounter = 0;
    public boolean boss = false;

    public boolean attacking = false;
    public int motion1_duration = 5;
    public int motion2_duration = 25;

    public boolean knockBack = false;
    public int knockBackCounter = 0;
    public String knockBackDirection;
    public Entity attacker;

    public boolean guarding = false;
    public int guardCounter = 0;
    public boolean offBalance = false;
    public int offBalanceCounter = 0;

    public boolean onPath = false;
    public int pathCounter = 0;
    public boolean sleep = false;
    public boolean temp = false;
    public boolean drawing = true;

    public Entity loot;
    public boolean opened = false;

    // Inventory items
    public boolean stackable = false;
    public int amount = 1;
    public String description = "";

    public int type; // 0 = player, 1 = npc, 2 = monster, 3 = projectile, 7 = pickup, 8 = obstacle

    public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
    public BufferedImage attackUp1, attackUp2, attackDown1, attackDown2,
                         attackLeft1, attackLeft2, attackRight1, attackRight2;
    public BufferedImage image, image2, image3;
    public String direction = "down";
    public String name;
    public boolean collision = false;

    public Rectangle attackArea = new Rectangle(0, 0, 0, 0);

    public int spriteCounter = 0;
    public int spriteNum = 1;

    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public int solidAreaDefaultX, solidAreaDefaultY;
    public boolean collisionOn = false;

    public int actionLockCounter = 0;

    public String dialogues[] = new String[20];
    public int dialogueIndex = 0;

    public Entity(GamePanel gp) {
        this.gp = gp;
    }

    // ------------------------------------------------------------------
    // Interaction / dialogue
    // ------------------------------------------------------------------

    public void setAction() {
    }

    public void speak() {

        if (dialogues[dialogueIndex] == null) {
            dialogueIndex = 0;
        }

        gp.ui.currentDialogue = dialogues[dialogueIndex];
        dialogueIndex++;

        switch (gp.player.direction) {
            case "up":
                direction = "down";
                break;
            case "down":
                direction = "up";
                break;
            case "left":
                direction = "right";
                break;
            case "right":
                direction = "left";
                break;
        }
    }

    public boolean hasMoreDialogues() {
        return dialogues[dialogueIndex] != null;
    }

    public void resetDialogue() {
        dialogueIndex = 0;
    }

    public void interact(Entity user) {
    }

    /**
     * @return true when the item was actually consumed/used.
     */
    public boolean use(Entity entity) {
        return false;
    }

    public void setLoot(Entity loot) {
        this.loot = loot;
    }

    // ------------------------------------------------------------------
    // Update
    // ------------------------------------------------------------------

    public void update() {

        if (sleep == true || alive == false || dying == true) {
            return;
        }

        if (attacking == true) {
            attacking();
        }
        else if (knockBack == true) {

            collisionOn = false;
            gp.cChecker.checkTile(this);
            gp.cChecker.checkObject(this, false);
            gp.cChecker.checkEntity(this, gp.npc[gp.currentMap]);
            gp.cChecker.checkEntity(this, gp.monster[gp.currentMap]);

            if (collisionOn == true) {
                knockBackCounter = 0;
                knockBack = false;
                speed = defaultSpeed;
            }
            else {
                moveInDirection(knockBackDirection);
                knockBackCounter++;
                if (knockBackCounter > 10) {
                    knockBackCounter = 0;
                    knockBack = false;
                    speed = defaultSpeed;
                }
            }
        }
        else {

            setAction();

            checkCollision();

            if (collisionOn == false) {
                moveInDirection(direction);
            }

            spriteCounter++;
            if (spriteCounter > 12) {
                if (spriteNum == 1) {
                    spriteNum = 2;
                }
                else if (spriteNum == 2) {
                    spriteNum = 1;
                }
                spriteCounter = 0;
            }
        }

        // Invincibility / blinking
        if (invincible == true) {
            invincibleCounter++;
            if (invincibleCounter > 40) {
                invincible = false;
                transparent = false;
                invincibleCounter = 0;
            }
        }

        // Parry stun
        if (offBalance == true) {
            offBalanceCounter++;
            if (offBalanceCounter > 60) {
                offBalance = false;
                offBalanceCounter = 0;
            }
        }

        if (hpBarOn == true && boss == false) {
            hpBarCounter++;
            if (hpBarCounter > 300) {
                hpBarOn = false;
                hpBarCounter = 0;
            }
        }
    }

    public void checkCollision() {

        collisionOn = false;
        gp.cChecker.checkTile(this);
        gp.cChecker.checkObject(this, false);
        gp.cChecker.checkEntity(this, gp.npc[gp.currentMap]);
        gp.cChecker.checkEntity(this, gp.monster[gp.currentMap]);

        boolean contactPlayer = gp.cChecker.checkPlayer(this);

        if (this.type == type_monster && contactPlayer == true) {
            damagePlayer(attack);
        }
    }

    public void moveInDirection(String dir) {

        if (dir == null) {
            return;
        }

        switch (dir) {
            case "up":
                worldY -= speed;
                break;
            case "down":
                worldY += speed;
                break;
            case "left":
                worldX -= speed;
                break;
            case "right":
                worldX += speed;
                break;
        }
    }

    public void attacking() {

        spriteCounter++;

        if (spriteCounter <= motion1_duration) {
            spriteNum = 1;
        }

        if (spriteCounter > motion1_duration && spriteCounter <= motion2_duration) {

            spriteNum = 2;

            int currentWorldX = worldX;
            int currentWorldY = worldY;
            int solidAreaWidth = solidArea.width;
            int solidAreaHeight = solidArea.height;

            switch (direction) {
                case "up":
                    worldY -= attackArea.height;
                    break;
                case "down":
                    worldY += attackArea.height;
                    break;
                case "left":
                    worldX -= attackArea.width;
                    break;
                case "right":
                    worldX += attackArea.width;
                    break;
            }

            solidArea.width = attackArea.width;
            solidArea.height = attackArea.height;

            if (type == type_monster) {
                if (gp.cChecker.checkPlayer(this) == true) {
                    damagePlayer(attack);
                }
            }

            worldX = currentWorldX;
            worldY = currentWorldY;
            solidArea.width = solidAreaWidth;
            solidArea.height = solidAreaHeight;
        }

        if (spriteCounter > motion2_duration) {
            spriteNum = 1;
            spriteCounter = 0;
            attacking = false;
        }
    }

    public void damagePlayer(int incomingAttack) {

        if (gp.keyH.godModeOn == true) {
            return;
        }
        if (gp.player.invincible == true) {
            return;
        }

        int damage = incomingAttack - gp.player.defense;
        String oppositeDirection = getOppositeDirection(direction);

        if (gp.player.guarding == true && gp.player.direction.equals(oppositeDirection)) {

            if (gp.player.guardCounter < 10) {
                // PARRY
                damage = 0;
                gp.playSE(11);
                setKnockBack(this, gp.player, Math.max(1, gp.player.attack));
                offBalance = true;
                spriteCounter -= 60;
            }
            else {
                // NORMAL GUARD
                damage /= 3;
                gp.playSE(8);
            }
        }
        else {
            gp.playSE(7);
        }

        if (damage < 0) {
            damage = 0;
        }

        if (damage > 0) {
            gp.player.life -= damage;
        }

        // A guard also grants a short moment of safety.
        gp.player.invincible = true;
        gp.player.transparent = true;
        gp.player.invincibleCounter = 0;

        if (knockBackPower > 0 && damage > 0) {
            setKnockBack(gp.player, this, knockBackPower);
        }
    }

    public void setKnockBack(Entity target, Entity attacker, int knockBackPower) {
        target.attacker = attacker;
        target.knockBackDirection = attacker.direction;
        target.speed += knockBackPower;
        target.knockBack = true;
    }

    public String getOppositeDirection(String direction) {
        switch (direction) {
            case "up":
                return "down";
            case "down":
                return "up";
            case "left":
                return "right";
            case "right":
                return "left";
        }
        return "";
    }

    // ------------------------------------------------------------------
    // Distance / detection helpers
    // ------------------------------------------------------------------

    public int getCenterX() {
        BufferedImage b = left1 != null ? left1 : (down1 != null ? down1 : null);
        int w = (b != null) ? b.getWidth() : gp.tileSize;
        return worldX + w / 2;
    }

    public int getCenterY() {
        BufferedImage b = up1 != null ? up1 : (down1 != null ? down1 : null);
        int h = (b != null) ? b.getHeight() : gp.tileSize;
        return worldY + h / 2;
    }

    public int getScreenX() {
        return worldX - gp.player.worldX + gp.player.screenX;
    }

    public int getScreenY() {
        return worldY - gp.player.worldY + gp.player.screenY;
    }

    public boolean inCamera() {
        int sx = getScreenX();
        int sy = getScreenY();
        int margin = gp.tileSize * 6;
        return sx + margin > 0 && sx - margin < gp.screenWidth
            && sy + margin > 0 && sy - margin < gp.screenHeight;
    }

    public int getXdistance(Entity target) {
        return Math.abs(getCenterX() - target.getCenterX());
    }

    public int getYdistance(Entity target) {
        return Math.abs(getCenterY() - target.getCenterY());
    }

    public int getTileDistance(Entity target) {
        return (getXdistance(target) + getYdistance(target)) / gp.tileSize;
    }

    public int getGoalCol(Entity target) {
        int col = (target.worldX + target.solidArea.x) / gp.tileSize;
        return Math.max(0, Math.min(gp.maxWorldCol - 1, col));
    }

    public int getGoalRow(Entity target) {
        int row = (target.worldY + target.solidArea.y) / gp.tileSize;
        return Math.max(0, Math.min(gp.maxWorldRow - 1, row));
    }

    public void getRandomDirection(int interval) {

        actionLockCounter++;

        if (actionLockCounter >= interval) {

            Random random = new Random();
            int i = random.nextInt(100) + 1;

            if (i <= 25) {
                direction = "up";
            }
            else if (i > 25 && i <= 50) {
                direction = "down";
            }
            else if (i > 50 && i <= 75) {
                direction = "left";
            }
            else {
                direction = "right";
            }

            actionLockCounter = 0;
        }
    }

    public void moveTowardPlayer(int interval) {

        actionLockCounter++;

        if (actionLockCounter >= interval) {

            if (getXdistance(gp.player) > getYdistance(gp.player)) {
                if (gp.player.getCenterX() > getCenterX()) {
                    direction = "right";
                }
                else {
                    direction = "left";
                }
            }
            else {
                if (gp.player.getCenterY() > getCenterY()) {
                    direction = "down";
                }
                else {
                    direction = "up";
                }
            }

            actionLockCounter = 0;
        }
    }

    public void checkStartChasingOrNot(Entity target, int distance, int rate) {
        if (getTileDistance(target) < distance) {
            if (new Random().nextInt(rate) == 0) {
                onPath = true;
            }
        }
    }

    public void checkStopChasingOrNot(Entity target, int distance, int rate) {
        if (getTileDistance(target) > distance) {
            if (new Random().nextInt(rate) == 0) {
                onPath = false;
            }
        }
    }

    public void checkAttackOrNot(int rate, int straight, int horizontal) {

        if (attacking == true) {
            return;
        }

        int xDistance = getXdistance(gp.player);
        int yDistance = getYdistance(gp.player);

        if (xDistance < horizontal && yDistance < straight) {
            if (new Random().nextInt(rate) == 0) {
                attacking = true;
                spriteCounter = 0;
            }
        }
    }

    public void searchPath(int goalCol, int goalRow) {

        // Path finding is expensive; recalculate only a few times per second.
        pathCounter++;
        if (pathCounter % 8 != 0) {
            return;
        }

        int startCol = (worldX + solidArea.x) / gp.tileSize;
        int startRow = (worldY + solidArea.y) / gp.tileSize;

        gp.pFinder.setNodes(startCol, startRow, goalCol, goalRow, this);

        if (gp.pFinder.search() == true && gp.pFinder.pathList.size() > 0) {

            int nextX = gp.pFinder.pathList.get(0).col * gp.tileSize;
            int nextY = gp.pFinder.pathList.get(0).row * gp.tileSize;

            int centerX = worldX + solidArea.x + solidArea.width / 2;
            int centerY = worldY + solidArea.y + solidArea.height / 2;
            int targetCenterX = nextX + gp.tileSize / 2;
            int targetCenterY = nextY + gp.tileSize / 2;

            if (Math.abs(targetCenterX - centerX) > Math.abs(targetCenterY - centerY)) {
                direction = (targetCenterX > centerX) ? "right" : "left";
            }
            else {
                direction = (targetCenterY > centerY) ? "down" : "up";
            }
        }
    }

    // ------------------------------------------------------------------
    // Drops
    // ------------------------------------------------------------------

    public void checkDrop() {
    }

    public void dropItem(Entity droppedItem) {

        for (int i = 0; i < gp.obj[gp.currentMap].length; i++) {
            if (gp.obj[gp.currentMap][i] == null) {
                gp.obj[gp.currentMap][i] = droppedItem;
                gp.obj[gp.currentMap][i].worldX = worldX;
                gp.obj[gp.currentMap][i].worldY = worldY;
                break;
            }
        }
    }

    // ------------------------------------------------------------------
    // Drawing
    // ------------------------------------------------------------------

    public void changeAlpha(Graphics2D g2, float alphaValue) {
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alphaValue));
    }

    public void dyingAnimation(Graphics2D g2) {

        dyingCounter++;
        int i = 5;

        if (dyingCounter <= i) {
            changeAlpha(g2, 0f);
        }
        else if (dyingCounter <= i * 2) {
            changeAlpha(g2, 1f);
        }
        else if (dyingCounter <= i * 3) {
            changeAlpha(g2, 0f);
        }
        else if (dyingCounter <= i * 4) {
            changeAlpha(g2, 1f);
        }
        else if (dyingCounter <= i * 5) {
            changeAlpha(g2, 0f);
        }
        else if (dyingCounter <= i * 6) {
            changeAlpha(g2, 1f);
        }
        else if (dyingCounter <= i * 7) {
            changeAlpha(g2, 0f);
        }
        else if (dyingCounter <= i * 8) {
            changeAlpha(g2, 1f);
        }
        else {
            changeAlpha(g2, 1f);
            dying = false;
            alive = false;
        }
    }

    public void draw(Graphics2D g2) {

        if (drawing == false) {
            return;
        }
        if (inCamera() == false) {
            return;
        }

        BufferedImage sprite = null;
        int screenX = getScreenX();
        int screenY = getScreenY();

        if (attacking == true) {
            switch (direction) {
                case "up":
                    sprite = (spriteNum == 1) ? attackUp1 : attackUp2;
                    if (sprite != null) {
                        screenY -= (sprite.getHeight() - gp.tileSize);
                    }
                    break;
                case "down":
                    sprite = (spriteNum == 1) ? attackDown1 : attackDown2;
                    break;
                case "left":
                    sprite = (spriteNum == 1) ? attackLeft1 : attackLeft2;
                    if (sprite != null) {
                        screenX -= (sprite.getWidth() - gp.tileSize);
                    }
                    break;
                case "right":
                    sprite = (spriteNum == 1) ? attackRight1 : attackRight2;
                    break;
            }
        }
        else {
            switch (direction) {
                case "up":
                    sprite = (spriteNum == 1) ? up1 : up2;
                    break;
                case "down":
                    sprite = (spriteNum == 1) ? down1 : down2;
                    break;
                case "left":
                    sprite = (spriteNum == 1) ? left1 : left2;
                    break;
                case "right":
                    sprite = (spriteNum == 1) ? right1 : right2;
                    break;
            }
        }

        if (sprite == null) {
            sprite = image;
        }
        if (sprite == null) {
            return;
        }

        if (transparent == true || invincible == true) {
            changeAlpha(g2, 0.4f);
        }

        if (dying == true) {
            dyingAnimation(g2);
        }

        g2.drawImage(sprite, screenX, screenY, null);

        // Small life bar over monsters that have just been hit
        if (type == type_monster && hpBarOn == true && alive == true && boss == false) {
            int barWidth = sprite.getWidth();
            int barX = screenX;
            int barY = screenY - 12;
            g2.setColor(new Color(35, 35, 35));
            g2.fillRect(barX - 1, barY - 1, barWidth + 2, 8);
            g2.setColor(new Color(255, 0, 30));
            double oneScale = (double) barWidth / maxLife;
            g2.fillRect(barX, barY, (int) (oneScale * Math.max(0, life)), 6);
        }

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    }

    // ------------------------------------------------------------------
    // Image helper
    // ------------------------------------------------------------------

    public BufferedImage setup(String imagePath, int width, int height) {

        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;

        try {
            image = ImageIO.read(getClass().getResourceAsStream("/" + imagePath + ".png"));
            image = uTool.scaleImage(image, width, height);
        } catch (IOException | NullPointerException e) {
            e.printStackTrace();
        }

        return image;
    }
}