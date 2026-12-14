package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    GamePanel gp;

    public boolean upPressed, downPressed, leftPressed, rightPressed;
    public boolean checkDrawTime = false;
    public boolean enterPressed = false;
    public boolean spacePressed = false;
    public boolean godModeOn = false;

    public KeyHandler(GamePanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int code = e.getKeyCode();

        // TITLE STATE
        if (gp.gameState == gp.titleState) {

            if (code == KeyEvent.VK_W) {
                gp.ui.commandNum--;
                if (gp.ui.commandNum < 0) {
                    gp.ui.commandNum = 1;
                }
            }

            if (code == KeyEvent.VK_S) {
                gp.ui.commandNum++;
                if (gp.ui.commandNum > 1) {
                    gp.ui.commandNum = 0;
                }
            }

            if (code == KeyEvent.VK_ENTER) {
                if (gp.ui.commandNum == 0) {
                    gp.resetGame();
                    gp.playMusic(0);
                    enterPressed = false;
                    spacePressed = false;
                }
                if (gp.ui.commandNum == 1) {
                    System.exit(0);
                }
            }
        }

        // PLAY STATE
        else if (gp.gameState == gp.playState) {

            if (code == KeyEvent.VK_W) {
                upPressed = true;
            }

            if (code == KeyEvent.VK_S) {
                downPressed = true;
            }

            if (code == KeyEvent.VK_A) {
                leftPressed = true;
            }

            if (code == KeyEvent.VK_D) {
                rightPressed = true;
            }

            if (code == KeyEvent.VK_SPACE) {
                spacePressed = true;
            }

            if (code == KeyEvent.VK_T) {
                checkDrawTime = !checkDrawTime;
            }

            if (code == KeyEvent.VK_G) {
                godModeOn = !godModeOn;
            }

            if (code == KeyEvent.VK_P) {
                gp.gameState = gp.pauseState;
                upPressed = false;
                downPressed = false;
                leftPressed = false;
                rightPressed = false;
                spacePressed = false;
            }

            if (code == KeyEvent.VK_C) {
                gp.gameState = gp.characterState;
                upPressed = false;
                downPressed = false;
                leftPressed = false;
                rightPressed = false;
                spacePressed = false;
                enterPressed = false;
            }

            if (code == KeyEvent.VK_ENTER) {
                enterPressed = true;
            }
        }

        // PAUSE STATE
        else if (gp.gameState == gp.pauseState) {
            if (code == KeyEvent.VK_P) {
                gp.gameState = gp.playState;
            }
        }

        // DIALOGUE STATE
        else if (gp.gameState == gp.dialogueState) {
            if (code == KeyEvent.VK_ENTER) {
                gp.player.advanceDialogue();
            }
        }

        // CHARACTER / INVENTORY STATE
        else if (gp.gameState == gp.characterState) {

            if (code == KeyEvent.VK_C || code == KeyEvent.VK_ESCAPE || code == KeyEvent.VK_P) {
                gp.gameState = gp.playState;
            }

            if (code == KeyEvent.VK_W) {
                if (gp.ui.slotRow > 0) {
                    gp.ui.slotRow--;
                    gp.playSE(1);
                }
            }

            if (code == KeyEvent.VK_S) {
                if (gp.ui.slotRow < 3) {
                    gp.ui.slotRow++;
                    gp.playSE(1);
                }
            }

            if (code == KeyEvent.VK_A) {
                if (gp.ui.slotCol > 0) {
                    gp.ui.slotCol--;
                    gp.playSE(1);
                }
            }

            if (code == KeyEvent.VK_D) {
                if (gp.ui.slotCol < 4) {
                    gp.ui.slotCol++;
                    gp.playSE(1);
                }
            }

            if (code == KeyEvent.VK_ENTER) {
                gp.player.selectItem();
            }
        }

        // GAME OVER STATE
        else if (gp.gameState == gp.gameOverState) {

            if (code == KeyEvent.VK_W) {
                gp.ui.commandNum--;
                if (gp.ui.commandNum < 0) {
                    gp.ui.commandNum = 1;
                }
            }

            if (code == KeyEvent.VK_S) {
                gp.ui.commandNum++;
                if (gp.ui.commandNum > 1) {
                    gp.ui.commandNum = 0;
                }
            }

            if (code == KeyEvent.VK_ENTER) {
                if (gp.ui.commandNum == 0) {
                    gp.resetGame();
                    gp.playMusic(0);
                }
                if (gp.ui.commandNum == 1) {
                    System.exit(0);
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W) {
            upPressed = false;
        }

        if (code == KeyEvent.VK_S) {
            downPressed = false;
        }

        if (code == KeyEvent.VK_A) {
            leftPressed = false;
        }

        if (code == KeyEvent.VK_D) {
            rightPressed = false;
        }

        if (code == KeyEvent.VK_SPACE) {
            spacePressed = false;
        }
    }
}
