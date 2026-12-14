package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import entity.Entity;
import object.OBJ_Heart;

public class UI {

    GamePanel gp;
    Graphics2D g2;
    Font maruMonica;
    BufferedImage heart_full, heart_half, heart_blank;
    public String currentDialogue = "";
    public int commandNum = 0;
    public int slotCol = 0;
    public int slotRow = 0;

    public UI(GamePanel gp) {
        this.gp = gp;

        try {
            InputStream is = getClass().getResourceAsStream("/res/font/x12y16pxMaruMonica.ttf");

            if (is == null) {
                throw new IOException("No se encontro la fuente /res/font/x12y16pxMaruMonica.ttf");
            }

            maruMonica = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            maruMonica = new Font("Arial", Font.PLAIN, 40);
        }

        Entity heart = new OBJ_Heart(gp);
        heart_full = heart.image;
        heart_half = heart.image2;
        heart_blank = heart.image3;
    }

    public void draw(Graphics2D g2) {

        this.g2 = g2;

        g2.setFont(maruMonica);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(Color.white);

        if (gp.gameState == gp.titleState) {
            drawTitleScreen();
        }
        if (gp.gameState == gp.playState) {
            drawPlayerLife();
            drawCoinAndKeys();
            drawBossLife();
        }
        if (gp.gameState == gp.pauseState) {
            drawPauseScreen();
            drawPlayerLife();
            drawCoinAndKeys();
        }
        if (gp.gameState == gp.dialogueState) {
            drawDialogueScreen();
        }
        if (gp.gameState == gp.characterState) {
            drawCharacterScreen();
            drawInventory();
        }
        if (gp.gameState == gp.gameOverState) {
            drawGameOverScreen();
        }
    }

    public int getXforCenteredText(String text) {

        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth / 2 - length / 2;

        return x;
    }

    public void drawPauseScreen() {

        g2.setColor(new Color(0, 0, 0, 160));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 80F));

        String text = "PAUSED";
        int x = getXforCenteredText(text);
        int y = gp.screenHeight / 2;

        g2.setColor(Color.white);
        g2.drawString(text, x, y);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 24F));

        String[] controls = {
            "WASD - Move",
            "ENTER - Talk / open chest / attack",
            "SPACE - Guard",
            "C - Inventory",
            "P - Resume"
        };

        y += gp.tileSize;

        for (String line : controls) {
            x = getXforCenteredText(line);
            g2.drawString(line, x, y);
            y += 32;
        }
    }

    public void drawSubWindow(int x, int y, int width, int height) {

        Color c = new Color(0, 0, 0, 210);
        g2.setColor(c);
        g2.fillRoundRect(x, y, width, height, 35, 35);

        c = new Color(255, 255, 255);
        g2.setColor(c);
        g2.setStroke(new BasicStroke(5));
        g2.drawRoundRect(x + 5, y + 5, width - 10, height - 10, 25, 25);
    }

    public void drawDialogueScreen() {

        int x = gp.tileSize * 2;
        int y = gp.tileSize / 2;
        int width = gp.screenWidth - (gp.tileSize * 4);
        int height = gp.tileSize * 4;

        drawSubWindow(x, y, width, height);

        g2.setColor(Color.white);
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 32F));
        x += gp.tileSize;
        y += gp.tileSize;

        if (currentDialogue != null) {
            for (String line : currentDialogue.split("\n")) {
                g2.drawString(line, x, y);
                y += 40;
            }
        }
    }

    public void drawPlayerLife() {

        int x = gp.tileSize / 2;
        int y = gp.tileSize / 2;

        // Empty hearts (maximum life)
        for (int i = 0; i < gp.player.maxLife / 2; i++) {
            g2.drawImage(heart_blank, x, y, null);
            x += gp.tileSize;
        }

        // Current life
        x = gp.tileSize / 2;
        int remaining = gp.player.life;

        for (int i = 0; i < gp.player.maxLife / 2; i++) {
            if (remaining >= 2) {
                g2.drawImage(heart_full, x, y, null);
            }
            else if (remaining == 1) {
                g2.drawImage(heart_half, x, y, null);
            }
            remaining -= 2;
            x += gp.tileSize;
        }
    }

    public void drawCoinAndKeys() {

        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 24F));

        int y = gp.tileSize / 2 + gp.tileSize + 20;

        g2.setColor(new Color(255, 230, 120));
        g2.drawString("COINS: " + gp.player.coin, gp.tileSize / 2, y);

        g2.setColor(new Color(210, 230, 255));
        g2.drawString("KEYS: " + gp.player.keys, gp.tileSize / 2, y + 30);
    }

    public int getItemIndexOnSlot() {
        return slotCol + (slotRow * 5);
    }

    public void drawCharacterScreen() {

        // Dark veil so the inventory reads clearly over the world
        g2.setColor(new Color(0, 0, 0, 170));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        int frameX = 24;
        int frameY = 24;
        int frameWidth = 328;
        int frameHeight = 528;

        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        g2.setColor(new Color(255, 245, 210));
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 38F));
        g2.drawString("STATUS", frameX + 24, frameY + 58);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 24F));

        int textX = frameX + 24;
        int textY = frameY + 110;
        int lineHeight = 34;

        g2.setColor(Color.white);
        g2.drawString("LIFE: " + gp.player.life + " / " + gp.player.maxLife, textX, textY);
        textY += lineHeight;
        g2.drawString("ATTACK: " + gp.player.attack, textX, textY);
        textY += lineHeight;
        g2.drawString("DEFENSE: " + gp.player.defense, textX, textY);
        textY += lineHeight;

        g2.setColor(new Color(255, 230, 120));
        g2.drawString("COINS: " + gp.player.coin, textX, textY);
        textY += lineHeight;

        g2.setColor(new Color(210, 230, 255));
        g2.drawString("KEYS: " + gp.player.keys, textX, textY);
        textY += lineHeight;

        g2.setColor(Color.white);
        g2.drawString("ARMOR:", textX, textY);
        textY += lineHeight;

        g2.setColor(gp.player.hasFullKnight ? new Color(255, 220, 120) : new Color(170, 170, 170));
        g2.drawString(gp.player.hasFullKnight ? "FullKnight" : "None", textX + 24, textY);
        textY += lineHeight * 2;

        g2.setColor(new Color(190, 190, 190));
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 20F));
        g2.drawString("WASD: move cursor", textX, textY);
        textY += 28;
        g2.drawString("ENTER: use / equip", textX, textY);
        textY += 28;
        g2.drawString("C / ESC: close", textX, textY);
    }

    public void drawInventory() {

        int frameX = 384;
        int frameY = 24;
        int frameWidth = 360;
        int frameHeight = 240;

        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        g2.setColor(new Color(255, 245, 210));
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 30F));
        g2.drawString("INVENTORY", frameX + 20, frameY + 40);

        final int slotSize = gp.tileSize + 3;
        final int slotXstart = frameX + (frameWidth - slotSize * 5) / 2;
        final int slotYstart = frameY + 56;

        int slotX = slotXstart;
        int slotY = slotYstart;

        for (int i = 0; i < gp.player.inventory.size(); i++) {

            Entity item = gp.player.inventory.get(i);

            if (item == null) {
                continue;
            }

            // Highlight the equipped FullKnight armor
            if (item.type == item.type_armor && gp.player.hasFullKnight) {
                g2.setColor(new Color(240, 190, 90));
                g2.setStroke(new BasicStroke(3));
                g2.drawRoundRect(slotX, slotY, gp.tileSize, gp.tileSize, 10, 10);
            }

            g2.drawImage(item.down1, slotX, slotY, gp.tileSize, gp.tileSize, null);

            if (item.amount > 1) {
                g2.setFont(g2.getFont().deriveFont(Font.BOLD, 22F));
                String amount = "" + item.amount;
                int amountX = slotX + gp.tileSize - g2.getFontMetrics().stringWidth(amount) - 2;
                int amountY = slotY + gp.tileSize - 2;

                g2.setColor(new Color(60, 60, 60));
                g2.drawString(amount, amountX + 1, amountY + 1);
                g2.setColor(Color.white);
                g2.drawString(amount, amountX, amountY);
            }

            slotX += slotSize;

            if ((i + 1) % 5 == 0) {
                slotX = slotXstart;
                slotY += slotSize;
            }
        }

        // Cursor
        int cursorX = slotXstart + slotSize * slotCol;
        int cursorY = slotYstart + slotSize * slotRow;
        g2.setColor(Color.white);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(cursorX, cursorY, gp.tileSize, gp.tileSize, 10, 10);

        // Description of the selected item
        int dFrameX = frameX;
        int dFrameY = frameY + frameHeight + 12;
        int dFrameWidth = frameWidth;
        int dFrameHeight = 156;

        int itemIndex = getItemIndexOnSlot();

        if (itemIndex < gp.player.inventory.size()) {

            drawSubWindow(dFrameX, dFrameY, dFrameWidth, dFrameHeight);

            g2.setColor(Color.white);
            g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 22F));

            int textX = dFrameX + 20;
            int textY = dFrameY + 38;

            for (String line : gp.player.inventory.get(itemIndex).description.split("\n")) {
                g2.drawString(line, textX, textY);
                textY += 26;
            }
        }
    }

    public void drawBossLife() {

        if (gp.currentMap != gp.mapBossRoom) {
            return;
        }

        Entity boss = null;

        for (int i = 0; i < gp.monster[gp.currentMap].length; i++) {
            if (gp.monster[gp.currentMap][i] != null
                    && gp.monster[gp.currentMap][i].boss == true
                    && gp.monster[gp.currentMap][i].alive == true
                    && gp.monster[gp.currentMap][i].dying == false) {
                boss = gp.monster[gp.currentMap][i];
                break;
            }
        }

        if (boss == null) {
            return;
        }

        int width = 400;
        int height = 20;
        int x = gp.screenWidth / 2 - width / 2;
        int y = 20;

        g2.setColor(new Color(20, 20, 20));
        g2.fillRect(x - 2, y - 2, width + 4, height + 4);

        g2.setColor(new Color(80, 0, 0));
        g2.fillRect(x, y, width, height);

        g2.setColor(new Color(210, 25, 40));
        int currentWidth = (int) ((double) width * boss.life / boss.maxLife);
        g2.fillRect(x, y, currentWidth, height);

        g2.setColor(Color.white);
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 20F));
        String text = "SKELETON LORD";
        g2.drawString(text, gp.screenWidth / 2 - (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth() / 2, y + height + 20);
    }

    public void drawTitleScreen() {

        // Background
        g2.setColor(new Color(22, 28, 42));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        g2.setColor(new Color(35, 48, 70));
        for (int i = 0; i < 12; i++) {
            g2.fillRect(0, i * gp.tileSize, gp.screenWidth, 2);
        }

        // Title
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 88F));
        String text = "Blue Boy";
        int x = getXforCenteredText(text);
        int y = gp.tileSize * 3;

        g2.setColor(new Color(0, 0, 0, 160));
        g2.drawString(text, x + 5, y + 5);

        g2.setColor(new Color(255, 245, 210));
        g2.drawString(text, x, y);

        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 52F));
        text = "ADVENTURE";
        x = getXforCenteredText(text);
        g2.setColor(new Color(150, 210, 255));
        g2.drawString(text, x, y + 60);

        // Character image
        x = gp.screenWidth / 2 - gp.tileSize;
        y += gp.tileSize * 2;
        if (gp.player.down1 != null) {
            g2.drawImage(gp.player.down1, x, y, gp.tileSize * 2, gp.tileSize * 2, null);
        }

        // Menu
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 48F));

        text = "NEW GAME";
        x = getXforCenteredText(text);
        y += gp.tileSize * 3;
        g2.setColor(commandNum == 0 ? Color.white : new Color(190, 190, 190));
        g2.drawString(text, x, y);
        if (commandNum == 0) {
            g2.drawString(">", x - gp.tileSize, y);
        }

        text = "QUIT";
        x = getXforCenteredText(text);
        y += gp.tileSize;
        g2.setColor(commandNum == 1 ? Color.white : new Color(190, 190, 190));
        g2.drawString(text, x, y);
        if (commandNum == 1) {
            g2.drawString(">", x - gp.tileSize, y);
        }
    }

    public void drawGameOverScreen() {

        g2.setColor(new Color(0, 0, 0, 190));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 72F));
        String text = "GAME OVER";
        int x = getXforCenteredText(text);
        int y = gp.screenHeight / 2 - gp.tileSize;

        g2.setColor(new Color(160, 0, 0));
        g2.drawString(text, x + 4, y + 4);
        g2.setColor(Color.white);
        g2.drawString(text, x, y);

        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 40F));

        text = "RETRY";
        x = getXforCenteredText(text);
        y += gp.tileSize * 2;
        g2.setColor(commandNum == 0 ? Color.white : new Color(180, 180, 180));
        g2.drawString(text, x, y);
        if (commandNum == 0) {
            g2.drawString(">", x - gp.tileSize, y);
        }

        text = "QUIT";
        x = getXforCenteredText(text);
        y += gp.tileSize;
        g2.setColor(commandNum == 1 ? Color.white : new Color(180, 180, 180));
        g2.drawString(text, x, y);
        if (commandNum == 1) {
            g2.drawString(">", x - gp.tileSize, y);
        }
    }
}
