package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{

    GamePanel gp;
    public boolean upPressed, downPressed, leftPressed, rightPressed, spacePressed, shotPressed, strongAttackPressed, enterPressed;
    boolean showDebugText = false;
    private boolean playingMusic = true;
    public String className;

    public KeyHandler(GamePanel gp){
        this.gp=gp;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        
    }

    public void chekcGameState(GamePanel gp){
        this.gp = gp;
    }    

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if(gp.gameState == gp.titleState){
            titleState(code);
        }

        else if(gp.gameState == gp.playState){
            playState(code);
        }

        else if(gp.gameState == gp.pauseState){
            pauseState(code);
        }

        else if(gp.gameState == gp.dialogueState){
            dialogueState(code);
        }
        
        else if(gp.gameState == gp.characterState){
            characterState(code);
        }

        else if(gp.gameState == gp.optionState){
            optionState(code);
        }

        else if(gp.gameState == gp.gameOverState){
            gameOverState(code);
        }
        
    }

    public void titleState(int code){
        if(gp.ui.titleSelectState == 0){
                if(code == KeyEvent.VK_UP || code == KeyEvent.VK_W){
                    gp.ui.commandNum --;
                    if(gp.ui.commandNum < 0){
                        gp.ui.commandNum = 2;
                    }
                }if(code == KeyEvent.VK_DOWN || code == KeyEvent.VK_S){
                    gp.ui.commandNum ++;
                    if(gp.ui.commandNum > 2){
                        gp.ui.commandNum = 0;
                    }
                }if(code == KeyEvent.VK_ENTER){
                    if(gp.ui.commandNum == 0){
                        gp.ui.titleSelectState = 1;
                    }if(gp.ui.commandNum == 1){

                    }if(gp.ui.commandNum == 2){
                        System.exit(0);
                    }
                }
            }else if (gp.ui.titleSelectState == 1){
                if (code == KeyEvent.VK_UP || code == KeyEvent.VK_W) {
                    gp.ui.commandNum --;
                    if(gp.ui.commandNum < 0){
                        gp.ui.commandNum = 3;
                    }
                }if(code == KeyEvent.VK_DOWN || code == KeyEvent.VK_S){
                    gp.ui.commandNum ++;
                    if(gp.ui.commandNum > 3){
                        gp.ui.commandNum = 0;
                    }
                }if(code == KeyEvent.VK_ENTER){
                    switch(gp.ui.commandNum){
                        case 0 -> {gp.player.setClass();  gp.gameState = gp.playState; gp.playMusic(0); gp.eSetter.setObject();}
                        case 1 -> {gp.player.setClass(); gp.gameState = gp.playState; gp.playMusic(0); gp.eSetter.setObject();}
                        case 2 -> {gp.player.setClass(); gp.gameState = gp.playState; gp.playMusic(0); gp.eSetter.setObject();}
                    }
                    
                    if(gp.ui.commandNum == 3){
                        gp.ui.titleSelectState = 0;
                    }
                }
            }
    }

     public void playState(int code){
        if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP){
            upPressed = true;
        }
        if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT){
            leftPressed = true;
        }
        if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN){
            downPressed = true;
        }
        if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT){
            rightPressed = true;
        }
        if(code == KeyEvent.VK_P){
            gp.gameState = gp.pauseState;
            playingMusic = false;
            if(playingMusic == false){
                gp.stopMusic();
            }
        }if(code == KeyEvent.VK_C){
            gp.gameState = gp.characterState;
        }
        if(code == KeyEvent.VK_M){
            if(playingMusic == true){
                gp.stopMusic();
                playingMusic = false;
            }else if(playingMusic == false){
                gp.playMusic(0);
                playingMusic = true;
            }
        }
        if(code == KeyEvent.VK_SPACE){
            spacePressed = true;
        }if(code == KeyEvent.VK_F){
            switch (gp.player.playerClass) {
                case "Warrior", "Assassin" -> {strongAttackPressed  = true;}
                case "Archer" -> {shotPressed = true;}
            }
        }
        if(code == KeyEvent.VK_T){
            if(showDebugText ==false){
                showDebugText = true;
            }
            else if(showDebugText == true){
                showDebugText = false;
            }
        }
        if(code == KeyEvent.VK_R){
            gp.tileM.loadMap("/Images/map/world1.txt");
        }
        if(code == KeyEvent.VK_ESCAPE){
            gp.gameState = gp.optionState;
        }
    }

    public void pauseState(int code){
        gp.stopMusic();
        if(code == KeyEvent.VK_P){
            gp.gameState = gp.playState;
            playingMusic = true;
            if(playingMusic == true){
                gp.playMusic(0);
            }
        }
    }

    public void dialogueState(int code){
        if(code == KeyEvent.VK_SPACE){
                gp.gameState = gp.playState;
        }
    }

    public void characterState(int code){
        if(code == KeyEvent.VK_C){
                gp.gameState = gp.playState;
        }
        if(code == KeyEvent.VK_W){
            if(gp.ui.slotRow != 0){
                gp.ui.slotRow --;
            }
        }
        if(code == KeyEvent.VK_A){
            if(gp.ui.slotCol != 0){
                gp.ui.slotCol --;
            }
        }
        if(code == KeyEvent.VK_S){
            if(gp.ui.slotRow != 3){
                gp.ui.slotRow ++;
            }
        }
        if(code == KeyEvent.VK_D){
            if(gp.ui.slotCol != 4){
                gp.ui.slotCol ++;
            }
        }
        if(code == KeyEvent.VK_ENTER){
            gp.player.selectItem();
        }
    }

    public void optionState(int code){
        if(code == KeyEvent.VK_ESCAPE){
            gp.gameState = gp.playState;
        }

        if(code == KeyEvent.VK_ENTER){
            enterPressed = true;
        }

        int maxCommandNum = 0;
        switch(gp.ui.subState){
            case 0 -> maxCommandNum = 5;
            case 3 -> maxCommandNum = 1;

        }
        if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP){
            gp.ui.commandNum --;
            if(gp.ui.commandNum < 0){
                gp.ui.commandNum = maxCommandNum;
            }
        }
        if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN){
            gp.ui.commandNum ++;
            if(gp.ui.commandNum > maxCommandNum){
                gp.ui.commandNum = 0;
            }
        }

        if(code == KeyEvent.VK_A){
            if(gp.ui.subState == 0){
                if(gp.ui.commandNum == 1 && gp.music.volumeScale > 0){
                    gp.music.volumeScale --;
                    gp.music.checkVolume();
                }
                if(gp.ui.commandNum == 2 && gp.se.volumeScale > 0){
                    gp.se.volumeScale --;
                }
            }
        }
        if(code == KeyEvent.VK_D){
            if(gp.ui.subState == 0){
                if(gp.ui.commandNum == 1 && gp.music.volumeScale < 5){
                    gp.music.volumeScale ++;
                    gp.music.checkVolume();
                }
            }
            if(gp.ui.commandNum == 2 && gp.se.volumeScale > 0){
                    gp.se.volumeScale ++;
                }
        }
    }

    public void gameOverState(int code){
        if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP){
            gp.ui.commandNum --;
            if(gp.ui.commandNum < 0){
                gp.ui.commandNum = 1;
            }
        }if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN){
            gp.ui.commandNum ++;
            if(gp.ui.commandNum > 1){
                gp.ui.commandNum = 0;
            }
        }
        if(code == KeyEvent.VK_ENTER){
            if(gp.ui.commandNum == 0){
                gp.gameState = gp.playState;
                // gp.retry();
            }else if(gp.ui.commandNum == 1){
                gp.gameState = gp.titleState;
                gp.ui.titleSelectState = 0;
                gp.stopMusic();
                // gp.restart();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W){
            upPressed = false;
        }
        if(code == KeyEvent.VK_A){
            leftPressed = false;
        }
        if(code == KeyEvent.VK_S){
            downPressed = false;
        }
        if(code == KeyEvent.VK_D){
            rightPressed = false;
        }if(code == KeyEvent.VK_F){
            shotPressed = false;
        }
        
    }

}