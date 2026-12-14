package entity;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import main.GamePanel;
import main.KeyHandler;
import object.OBJ_Door;
import object.OBJ_Potion_Red;

public class Player extends Entity {

    KeyHandler keyH;

    public final int screenX;
    public final int screenY;

    public boolean hasFullKnight = false;
    public boolean bossKeySold = false;
    public int coin = 0;
    public int keys = 0;

    // Inventory
    public ArrayList<Entity> inventory = new ArrayList<>();
    public final int maxInventorySize = 20;

    int standCounter = 0;
    Entity talkingNPC = null;

    BufferedImage guardImage;

    public Player(GamePanel gp, KeyHandler keyH) {
        super(gp);

        this.keyH = keyH;

        screenX = gp.screenWidth / 2 - (gp.tileSize / 2);
        screenY = gp.screenHeight / 2 - (gp.tileSize / 2);

        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        attackArea.width = 36;
        attackArea.height = 36;

        setDefaultValues();
        getPlayerImage();
        getPlayerAttackImage();
        getGuardImage();
    }

    public void setDefaultValues() {

        setDefaultPositions();

        speed = 4;
        defaultSpeed = 4;
        direction = "down";
        type = type_player;

        maxLife = 6; // 3 corazones (1 unidad = medio corazon)
        life = maxLife;
        attack = 5;
        defense = 1;
        knockBackPower = 2;

        coin = 0;
        keys = 0;
        hasFullKnight = false;
        bossKeySold = false;
        talkingNPC = null;

        setItems();

        invincible = false;
        transparent = false;
        attacking = false;
        guarding = false;
        knockBack = false;
        offBalance = false;
        alive = true;
        dying = false;
    }

    public void setItems() {

        inventory.clear();

        // Start with one potion so the inventory is useful from the beginning.
        inventory.add(new OBJ_Potion_Red(gp));
    }

    public void setDefaultPositions() {
        gp.currentMap = gp.mapOutside;
        gp.currentArea = gp.areaOutside;
        gp.nextArea = gp.areaOutside;

        worldX = gp.tileSize * 24;
        worldY = gp.tileSize * 22;
        direction = "down";
    }

    public void restoreStatus() {
        life = maxLife;
        invincible = false;
        transparent = false;
        attacking = false;
        guarding = false;
        knockBack = false;
        offBalance = false;
        invincibleCounter = 0;
        knockBackCounter = 0;
        guardCounter = 0;
        offBalanceCounter = 0;
        alive = true;
        dying = false;
        dyingCounter = 0;
    }

    public void getPlayerImage() {

        up1 = setup("res/player/PlayerUp1", gp.tileSize, gp.tileSize);
        up2 = setup("res/player/PlayerUp2", gp.tileSize, gp.tileSize);
        down1 = setup("res/player/PlayerDown1", gp.tileSize, gp.tileSize);
        down2 = setup("res/player/PlayerDown2", gp.tileSize, gp.tileSize);
        left1 = setup("res/player/PlayerStaticLeft", gp.tileSize, gp.tileSize);
        left2 = setup("res/player/PlayerLeft", gp.tileSize, gp.tileSize);
        right1 = setup("res/player/PlayerStaticRight", gp.tileSize, gp.tileSize);
        right2 = setup("res/player/PlayerRight", gp.tileSize, gp.tileSize);
    }

    public void getPlayerAttackImage() {

        // Solo hay una imagen de ataque por direccion: se usa en los dos frames.
        attackUp1 = setup("res/player/PlayerAttackUp", gp.tileSize, gp.tileSize * 2);
        attackUp2 = attackUp1;

        attackDown1 = setup("res/player/PlayerAttackDown", gp.tileSize, gp.tileSize * 2);
        attackDown2 = attackDown1;

        attackLeft1 = setup("res/player/PlayerAttackLeft", gp.tileSize * 2, gp.tileSize);
        attackLeft2 = attackLeft1;

        attackRight1 = setup("res/player/PlayerAttackRight", gp.tileSize * 2, gp.tileSize);
        attackRight2 = attackRight1;
    }

    public void getArmorImage() {

        down1 = setup("res/player/ArmoredPlayerDown1", gp.tileSize, gp.tileSize);
        down2 = setup("res/player/ArmoredPlayerDown2", gp.tileSize, gp.tileSize);
        left1 = setup("res/player/ArmoredPlayerStaticLeft", gp.tileSize, gp.tileSize);
        left2 = setup("res/player/ArmoredPlayerLeft", gp.tileSize, gp.tileSize);
        right1 = setup("res/player/ArmoredPlayerStaticRight", gp.tileSize, gp.tileSize);
        right2 = setup("res/player/ArmoredPlayerRight", gp.tileSize, gp.tileSize);

        up1 = setup("res/player/ArmoredPlayerUp1", gp.tileSize, gp.tileSize);
        up2 = setup("res/player/ArmoredPlayerUp2", gp.tileSize, gp.tileSize);
    }

    public void getGuardImage() {
        guardImage = setup("res/objects/ShieldIcon", gp.tileSize, gp.tileSize);
    }

    @Override
    public void update() {

        if (gp.gameState != gp.playState) {
            return;
        }

        // ---- Knockback ----
        if (knockBack == true) {

            guarding = false;
            guardCounter = 0;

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
        // ---- Attack ----
        else if (attacking == true) {

            guarding = false;
            guardCounter = 0;
            attacking();
        }
        // ---- Normal ----
        else {

            // Guard is evaluated before movement so it always works.
            if (keyH.spacePressed == true && hasFullKnight == true) {
                guarding = true;
                guardCounter++;
            }
            else {
                guarding = false;
                guardCounter = 0;
            }

            if (keyH.upPressed == true || keyH.downPressed == true
                    || keyH.leftPressed == true || keyH.rightPressed == true
                    || keyH.enterPressed == true) {

                if (keyH.upPressed == true) {
                    direction = "up";
                }
                else if (keyH.downPressed == true) {
                    direction = "down";
                }
                else if (keyH.leftPressed == true) {
                    direction = "left";
                }
                else if (keyH.rightPressed == true) {
                    direction = "right";
                }

                // Check Tile Collision
                collisionOn = false;
                gp.cChecker.checkTile(this);

                // Check Object Collision / interaction
                int objIndex = gp.cChecker.checkObject(this, true);
                pickUpObject(objIndex);
                if (gp.gameState != gp.playState) {
                    keyH.enterPressed = false;
                    return;
                }

                // Check NPC Collision
                int npcIndex = gp.cChecker.checkEntity(this, gp.npc[gp.currentMap]);
                interactNPC(npcIndex);
                if (gp.gameState != gp.playState) {
                    keyH.enterPressed = false;
                    return;
                }

                // Check Monster Collision
                int monsterIndex = gp.cChecker.checkEntity(this, gp.monster[gp.currentMap]);
                contactMonster(monsterIndex);

                // Check events (stairs, entrances)
                gp.eHandler.checkEvent();

                // If collision is false, player can move
                if (collisionOn == false && keyH.enterPressed == false) {
                    moveInDirection(direction);
                }

                keyH.enterPressed = false;

                spriteCounter++;
                if (spriteCounter > 8) {
                    if (spriteNum == 1) {
                        spriteNum = 2;
                    }
                    else if (spriteNum == 2) {
                        spriteNum = 1;
                    }
                    spriteCounter = 0;
                }
            }
            else {
                standCounter++;

                if (standCounter == 20) {
                    spriteNum = 1;
                    standCounter = 0;
                }
            }
        }

        // ---- Invincibility ----
        if (invincible == true) {
            invincibleCounter++;
            if (invincibleCounter > 60) {
                invincible = false;
                transparent = false;
                invincibleCounter = 0;
            }
        }

        if (offBalance == true) {
            offBalanceCounter++;
            if (offBalanceCounter > 60) {
                offBalance = false;
                offBalanceCounter = 0;
            }
        }

        if (life > maxLife) {
            life = maxLife;
        }

        // ---- Death ----
        if (life <= 0 && gp.keyH.godModeOn == false) {
            gp.gameState = gp.gameOverState;
            gp.ui.commandNum = 0;
            gp.stopMusic();
            gp.playSE(16);
        }
    }

    @Override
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

            int monsterIndex = gp.cChecker.checkEntity(this, gp.monster[gp.currentMap]);
            damageMonster(monsterIndex);

            // Destroy enemy projectiles with the attack
            int projectileIndex = gp.cChecker.checkEntity(this, gp.projectile[gp.currentMap]);
            if (projectileIndex != 999) {
                gp.projectile[gp.currentMap][projectileIndex] = null;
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

    public void damageMonster(int i) {

        if (i == 999) {
            return;
        }

        Entity monster = gp.monster[gp.currentMap][i];

        if (monster == null || monster.invincible == true || monster.dying == true) {
            return;
        }

        int damage = attack - monster.defense;

        // Extra damage against enemies unbalanced by a parry
        if (monster.offBalance == true) {
            damage = (attack * 3) - monster.defense;
        }

        if (damage < 0) {
            damage = 0;
        }

        monster.life -= damage;
        monster.invincible = true;
        monster.transparent = true;
        monster.invincibleCounter = 0;
        monster.hpBarOn = true;
        monster.hpBarCounter = 0;

        gp.playSE(6);

        if (knockBackPower > 0 && monster.boss == false) {
            setKnockBack(monster, this, knockBackPower);
        }

        if (monster.life <= 0) {
            monster.life = 0;
            monster.dying = true;
            monster.hpBarOn = false;
            monster.checkDrop();
        }
    }

    public void pickUpObject(int i) {

        if (i == 999) {
            return;
        }

        Entity object = gp.obj[gp.currentMap][i];

        if (object == null) {
            return;
        }

        if ("FullKnight".equals(object.name)) {
            gp.playSE(5);
            hasFullKnight = true;
            getArmorImage();
            canObtainItem(object);
            gp.obj[gp.currentMap][i] = null;
        }
        else if (object.type == type_pickupOnly) {
            object.use(this);
            gp.obj[gp.currentMap][i] = null;
        }
        else if (object.type == type_consumable || object.type == type_armor) {
            if (canObtainItem(object)) {
                gp.playSE(1);
                gp.obj[gp.currentMap][i] = null;
            }
            else {
                gp.playSE(8);
            }
        }
        else if (object.type == type_obstacle) {
            if (gp.keyH.enterPressed == true) {
                object.interact(this);
                gp.keyH.enterPressed = false;
                // Doors disappear so the doorway becomes walkable.
                // Chests stay in place so the player can see them opened.
                if (object.opened == true && OBJ_Door.objName.equals(object.name)) {
                    gp.obj[gp.currentMap][i] = null;
                }
            }
        }
    }

    public int searchItemInInventory(String itemName) {

        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).name.equals(itemName)) {
                return i;
            }
        }

        return 999;
    }

    public boolean canObtainItem(Entity item) {

        if (item == null) {
            return false;
        }

        if (item.stackable == true) {
            int index = searchItemInInventory(item.name);
            if (index != 999) {
                inventory.get(index).amount++;
                return true;
            }
        }

        if (inventory.size() < maxInventorySize) {
            inventory.add(item);
            return true;
        }

        return false;
    }

    public void selectItem() {

        if (gp.ui == null) {
            return;
        }

        int itemIndex = gp.ui.getItemIndexOnSlot();

        if (itemIndex >= inventory.size()) {
            return;
        }

        Entity selectedItem = inventory.get(itemIndex);

        if (selectedItem.type == type_consumable) {
            if (selectedItem.use(this) == true) {
                if (selectedItem.amount > 1) {
                    selectedItem.amount--;
                }
                else {
                    inventory.remove(itemIndex);
                }
            }
        }
        else if (selectedItem.type == type_armor) {
            if ("FullKnight".equals(selectedItem.name)) {
                hasFullKnight = true;
                getArmorImage();
                gp.ui.currentDialogue = "The FullKnight armor is equipped.";
                gp.gameState = gp.dialogueState;
            }
        }
        else {
            gp.ui.currentDialogue = "You cannot use this item here.";
            gp.gameState = gp.dialogueState;
        }
    }

    public void interactNPC(int i) {

        if (gp.keyH.enterPressed == true) {
            if (i != 999) {
                talkingNPC = gp.npc[gp.currentMap][i];
                gp.gameState = gp.dialogueState;
                gp.playSE(10);
                talkingNPC.speak();
            }
            else {
                if (hasFullKnight == true) {
                    attacking = true;
                    spriteCounter = 0;
                }
            }
        }
    }

    public void contactMonster(int i) {

        if (i == 999) {
            return;
        }

        Entity monster = gp.monster[gp.currentMap][i];

        if (monster != null && monster.dying == false && monster.alive == true) {
            monster.damagePlayer(monster.attack);
        }
    }

    public void advanceDialogue() {

        if (talkingNPC != null && talkingNPC.hasMoreDialogues()) {
            talkingNPC.speak();
        }
        else {
            if (talkingNPC != null) {
                talkingNPC.resetDialogue();
                talkingNPC = null;
            }
            gp.gameState = gp.playState;
        }
    }

    @Override
    public void draw(Graphics2D g2) {

        if (drawing == false) {
            return;
        }

        BufferedImage image = null;
        int tempScreenX = screenX;
        int tempScreenY = screenY;

        switch (direction) {
            case "up":
                if (attacking == false) {
                    image = (spriteNum == 1) ? up1 : up2;
                }
                else {
                    tempScreenY = screenY - gp.tileSize;
                    image = (spriteNum == 1) ? attackUp1 : attackUp2;
                }
                break;
            case "down":
                if (attacking == false) {
                    image = (spriteNum == 1) ? down1 : down2;
                }
                else {
                    image = (spriteNum == 1) ? attackDown1 : attackDown2;
                }
                break;
            case "left":
                if (attacking == false) {
                    image = (spriteNum == 1) ? left1 : left2;
                }
                else {
                    tempScreenX = screenX - gp.tileSize;
                    image = (spriteNum == 1) ? attackLeft1 : attackLeft2;
                }
                break;
            case "right":
                if (attacking == false) {
                    image = (spriteNum == 1) ? right1 : right2;
                }
                else {
                    image = (spriteNum == 1) ? attackRight1 : attackRight2;
                }
                break;
        }

        if (transparent == true) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f));
        }

        if (image != null) {
            g2.drawImage(image, tempScreenX, tempScreenY, null);
        }

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));

        // Shield icon while guarding
        if (guarding == true && guardImage != null) {
            int shieldSize = gp.tileSize - 16;
            int shieldX = screenX + (gp.tileSize - shieldSize) / 2;
            int shieldY = screenY + (gp.tileSize - shieldSize) / 2;
            g2.drawImage(guardImage, shieldX, shieldY, shieldSize, shieldSize, null);
        }
    }
}