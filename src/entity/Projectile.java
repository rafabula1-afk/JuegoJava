package entity;

import java.awt.Rectangle;

import main.GamePanel;

public class Projectile extends Entity {

    public Entity user;

    public Projectile(GamePanel gp) {
        super(gp);
        type = type_projectile;
        alive = false;
    }

    public void set(int worldX, int worldY, String direction, boolean alive, Entity user) {

        this.worldX = worldX;
        this.worldY = worldY;
        this.direction = direction;
        this.alive = alive;
        this.user = user;
        this.life = 60;
        this.spriteNum = 1;
        this.collisionOn = false;
    }

    @Override
    public void update() {

        if (alive == false) {
            return;
        }

        // Tile collision
        collisionOn = false;
        gp.cChecker.checkTile(this);

        if (collisionOn == true) {
            alive = false;
            return;
        }

        // Move
        switch (direction) {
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

        life--;
        if (life <= 0) {
            alive = false;
            return;
        }

        // Out of the map
        if (worldX < 0 || worldY < 0
                || worldX > gp.tileSize * gp.maxWorldCol
                || worldY > gp.tileSize * gp.maxWorldRow) {
            alive = false;
            return;
        }

        // Player collision
        Rectangle projectileArea = new Rectangle(
                worldX + solidArea.x, worldY + solidArea.y,
                solidArea.width, solidArea.height);
        Rectangle playerArea = new Rectangle(
                gp.player.worldX + gp.player.solidArea.x,
                gp.player.worldY + gp.player.solidArea.y,
                gp.player.solidArea.width,
                gp.player.solidArea.height);

        if (projectileArea.intersects(playerArea)) {
            if (user != null) {
                user.direction = direction;
                user.damagePlayer(attack);
            }
            alive = false;
        }
    }
}
