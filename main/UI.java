package main;

import entity.Entity;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.ArrayList;
import object.Heart;

public class UI {
    GamePanel gp;
    Graphics2D g2;
    Font arial_40, press_start_2p;
    BufferedImage keyImage, empty_heart, half_heart, full_heart;
    public boolean messageOn = false;
    // public String message = "";
    // int messageCounter = 0;
    ArrayList<String> message = new ArrayList<>();
    ArrayList<Integer> messageCounter = new ArrayList<>();
    public String currentDialog = "";
    public int commandNum = 0;
    public int titleSelectState = 0;
    public int slotCol = 0;
    public int slotRow = 0;
    public int subState = 0;
    
    public UI(GamePanel gp){    
        this.gp = gp;

        InputStream is = getClass().getResourceAsStream("/Images/Font/PressStart2P-Regular.ttf");
        try {
            press_start_2p = Font.createFont(Font.TRUETYPE_FONT, is);
            arial_40 = new Font("Arial", Font.BOLD, 16);
        } catch (Exception e) {
            e.printStackTrace();
        }

        
        // try {
        //     keyImage = ImageIO.read(getClass().getResourceAsStream("/Images/Objects/Key1.png"));

        // } catch (Exception e) {
        //     e.printStackTrace();
        // }
        
        Entity heart = new Heart(gp);
        empty_heart = heart.image1;
        half_heart = heart.image2;
        full_heart = heart.image3;
    }

    //Show Messages
    public void addMessage(String text){
        message.add(text);
        messageCounter.add(0);
        
    }

    //Draw screen in different game state
    public void draw(Graphics2D g2){
        this.g2 = g2;

        g2.setFont(press_start_2p);
        g2.setColor(Color.BLACK);

        //Title state
        if(gp.gameState == gp.titleState){
            titleScreen();
        }

        //Play state
        if(gp.gameState == gp.playState){
            drawPlayerLife();
            drawPlayerStaminaBar();
            drawMessage();
            g2.setFont(press_start_2p);
            g2.setColor(Color.BLACK);
            // g2.drawImage(keyImage, gp.tileSize/2, gp.tileSize/2, 40, 40,null);
            // g2.drawString(" x " + gp.player.hasKey,60, 50);
        }

        //Pause State
        if(gp.gameState == gp.pauseState){
            drawPlayerLife();
            pauseScreen();
        }

        //Dialogue State
        if(gp.gameState == gp.dialogueState){
            dialogueScreen();
        }

        //Character State
        if(gp.gameState == gp.characterState){
            characterScreen();
            inventoryScreen();
        }

        //Option State
        if(gp.gameState == gp.optionState){
            optionScreen();
        }

        //Game Over state
        if(gp.gameState == gp.gameOverState){
            gameOverScreen();
        }
    }

    public void drawPlayerLife(){
        int x = gp.tileSize/2;
        int y = gp.tileSize/2;
        int i =0;
        //Draw Max Life
        while (i < gp.player.maxLife/2){
            g2.drawImage(empty_heart, x, y, null);
            i++;
            x += gp.tileSize;
        }

        //Reset
        x = gp.tileSize/2;
        y = gp.tileSize/2;
        i = 0;

        while(i < gp.player.life){
            g2.drawImage(half_heart,x,y,null);
            i++;
            if(i<gp.player.life){
                g2.drawImage(full_heart,x,y,null);
            }
            i++;
            x+= gp.tileSize;
        }
    }

    public void drawPlayerStaminaBar(){
        double oneScale = (double)gp.tileSize/gp.player.maxStamina;
        double staminaBarValue = oneScale*gp.player.stamina;

        g2.setColor(new Color(35,35,35));
        g2.fillRect(gp.tileSize - 15, gp.tileSize + 40, gp.tileSize*3 + 30,20);

        g2.setColor(new Color(255, 244, 0));
        g2.fillRect(gp.tileSize- 16, gp.tileSize +39, (int)staminaBarValue * 3 + 30, 20);
    }

    public void drawMessage(){
        int messageX = gp.tileSize ;
         int messageY = gp.tileSize * 4;
         g2.setFont(g2.getFont().deriveFont(Font.BOLD, 12F));

         for(int i = 0; i < message.size(); i++){

            if(message.get(i) != null){

                g2.setColor(Color.BLACK);
                g2.drawString(message.get(i),messageX+1,messageY+1);

                g2.setColor(Color.white);
                g2.drawString(message.get(i),messageX,messageY);

                int counter = messageCounter.get(i) + 1; //messageCounter ++
                messageCounter.set(i,counter); //set the counter to the array
                messageY += 30;

                if(messageCounter.get(i) > 180){
                    message.remove(i);
                    messageCounter.remove(i);
                }

            }

         }
    }

    //Title Screen
    public void titleScreen(){
        if(titleSelectState == 0){
            //Background Color
            g2.setColor(new Color(0,100,139));
            g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

            //Title Word Style
            g2.setFont(g2.getFont().deriveFont(Font.BOLD,60F));
            String text = "DREAM ESCAPE";
            int x = getXforCenteredText(text);
            int y = gp.tileSize * 3;

            //Title Shadow
            g2.setColor(Color.BLACK);
            g2.drawString(text, x+7, y+7);

            //Title Word
            g2.setColor(Color.WHITE);
            g2.drawString(text, x, y);

            //Character
            x = gp.screenWidth/2 - gp.tileSize*2/2;
            y += gp.tileSize;
            g2.drawImage(gp.player.down1, x, y, gp.tileSize*2, gp.tileSize*2,null);

            //MENU 
            g2.setFont(g2.getFont().deriveFont(Font.BOLD, 30F));
            text = "NEW GAME";
            x = getXforCenteredText(text);
            y += gp.tileSize*3.5;
            g2.drawString(text, x, y);
            if(commandNum == 0){
                g2.drawString(">", x - gp.tileSize, y);
            }

            text = "LOAD GAME";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);
            if(commandNum == 1){
                g2.drawString(">", x - gp.tileSize, y);
            }

            text = "QUIT";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);
            if(commandNum == 2){
                g2.drawString(">", x - gp.tileSize, y);
            }
        }else if (titleSelectState == 1){
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

            g2.setColor(Color.WHITE);
            g2.setFont(g2.getFont().deriveFont(30F));

            String text = "Select your class";
            int x = getXforCenteredText(text);
            int y = gp.tileSize * 3;
            g2.drawString(text, x,y);

            text = "Warrior";
            x = getXforCenteredText(text);
            y += gp.tileSize*3;
            g2.drawString(text, x, y);
            if(commandNum == 0){
                g2.drawString(">", x - gp.tileSize, y);
            }

            text = "Assassin";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);
            if(commandNum == 1){
                g2.drawString(">", x - gp.tileSize, y);
            }

            text = "Archer";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);
            if(commandNum == 2){
                g2.drawString(">", x - gp.tileSize, y);
            }

            text = "Back";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);
            if(commandNum == 3){
                g2.drawString(">", x - gp.tileSize, y);
            }

        }        
    }

    //Pause Screen
    public void pauseScreen(){
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN,80F));
        String text = "PAUSED";
        int x = getXforCenteredText(text);
        int y = gp.screenHeight/2;

        g2.drawString(text, x, y);
    }

    //Dialogue Screen
    public void dialogueScreen(){
        int x = gp.tileSize*3/2;
        int y = gp.tileSize/2;
        int width = gp.screenWidth - (gp.tileSize*3);
        int height = gp.tileSize*4;

        drawsubWindow(x, y, width, height);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 20F));
        x += gp.tileSize;
        y += gp.tileSize;

        for(String line : currentDialog.split("\n")){
            g2.drawString(line, x, y);
            y += 40;
        }
    }
    
    public void characterScreen(){
        final int frameX = gp.tileSize;
        final int frameY = gp.tileSize;
        final int frameWidth = gp.tileSize * 5;
        final int frameHeight = gp.tileSize * 7;

        drawsubWindow(frameX, frameY, frameWidth, frameHeight);

        //Text
        g2.setColor(Color.white);
        g2.setFont(arial_40);
        g2.setFont(g2.getFont().deriveFont(20f));

        int textX = frameX + 20;
        int textY = frameY + gp.tileSize;
        final int lineHeight = 32;

        //Names
        g2.drawString("HP", textX, textY);
        textY += lineHeight;
        g2.drawString("Stamina", textX, textY);
        textY += lineHeight;
        g2.drawString("Attack", textX, textY);
        textY += lineHeight;
        g2.drawString("Defense", textX, textY);
        textY += lineHeight;
        g2.drawString("Attack Speed", textX, textY);
        textY += gp.tileSize*2;
        g2.drawString("Weapon", textX, textY);
        textY += gp.tileSize;
        g2.drawString("Armor", textX, textY);

        //Values
        int tailX = (frameX +frameWidth) - 30;
        
        //Reset textY
        textY = frameY + gp.tileSize;
        String value;

        if(gp.player.life < 0){
            gp.player.life = 0;
        }
        value = String.valueOf(gp.player.life + "/" + gp.player.maxLife);
        textX = getXforAllRightText(value, tailX);
        g2.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.stamina + "/" + gp.player.maxStamina);
        textX = getXforAllRightText(value, tailX);
        g2.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.attack);
        textX = getXforAllRightText(value, tailX);
        g2.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.defense);
        textX = getXforAllRightText(value, tailX);
        g2.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.attackSpeed);
        textX = getXforAllRightText(value, tailX);
        g2.drawString(value, textX, textY);
        textY += gp.tileSize*2;

        g2.drawImage(gp.player.currentWeapon.down1, tailX - gp.tileSize, textY - 24, null);
        textY += gp.tileSize ;
        g2.drawImage(gp.player.currentArmor.down1, tailX - gp.tileSize, textY - 25, null);
        

    }
    
    public void inventoryScreen(){
        //Frame
        int frameX = gp.tileSize*8;
        int frameY = gp.tileSize;
        int frameWidth = gp.tileSize * 6;
        int frameHeight = gp.tileSize * 5;
        drawsubWindow(frameX, frameY, frameWidth, frameHeight);

        //Slot
        final int slotXstart = frameX + 20;
        final int slotYstart = frameY + 20;
        int slotX = slotXstart;
        int slotY = slotYstart;
        int slotSize = gp.tileSize + 5;

        //Draw Player's Itemd
        for(int i = 0; i < gp.player.inventory.size(); i++){


            if(gp.player.inventory.get(i) == gp.player.currentWeapon || gp.player.inventory.get(i) == gp.player.currentArmor){
                g2.setColor(new Color(240,190,90));
                g2.fillRoundRect(slotX, slotY, gp.tileSize,gp.tileSize,10,10);
            }
            g2.drawImage(gp.player.inventory.get(i).down1, slotX, slotY, null);
            slotX +=slotSize;
            if(i == 4 || i == 9 || i == 14){
                slotX = slotXstart;
                slotY += slotSize;
            }
        }

        //Cursor
        int cursorX = slotXstart + (slotSize * slotCol);
        int cursorY = slotYstart + (slotSize * slotRow);
        int cursorWidth = gp.tileSize;
        int cursorHeight = gp.tileSize;

        //Draw Cursor
        g2.setColor(Color.white);
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10, 10);

        int dFrameX = frameX;
        int dFrameY = frameY + frameHeight + 10;
        int dFrameWidth = frameWidth;
        int dFrameHeight = gp.tileSize*3;

        //Draw Description
        int textX = dFrameX + 20;
        int textY = dFrameY + gp.tileSize;
        g2.setFont(g2.getFont().deriveFont(16F));

        int itemIndex = getItemIndexOnSlot();

        if(itemIndex < gp.player.inventory.size()){
            
            drawsubWindow(dFrameX, dFrameY, dFrameWidth, dFrameHeight);

            for(String line: gp.player.inventory.get(itemIndex).description.split("\n")){
                g2.drawString(line,textX, textY);
                textY += 32;
            }
        }
        
    }

    public void gameOverScreen(){
        g2.setColor(new Color(0,0,0,150));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        int x;
        int y;
        String  text;
        g2.setFont(g2.getFont().deriveFont(Font.BOLD,90F));

        text = "Game Over";
        //Shadow
        g2.setColor(Color.BLACK);
        x = getXforCenteredText(text);
        y = gp.tileSize * 4;
        g2.drawString(text, x, y);

        //Main
        g2.setColor(Color.white);
        x = getXforCenteredText(text);
        y = gp.tileSize * 4;
        g2.drawString(text, x - 4, y - 4);

        //Retry
        g2.setFont(g2.getFont().deriveFont(30F));
        text = "Retry";
        x = getXforCenteredText(text);
        y+=gp.tileSize*4;
        g2.drawString(text, x, y);
        if(commandNum == 0){
            g2.drawString(">", x - 40, y);
        }

        text = "Quit";
        x = getXforCenteredText(text);
        y+=gp.tileSize;
        g2.drawString(text, x, y);
        if(commandNum == 1){
            g2.drawString(">", x - 40, y);
        }
    }

    public void optionScreen(){

        g2.setColor(Color.white);
        g2.setFont(g2.getFont().deriveFont(16F));

        int frameX = gp.tileSize * 6;
        int frameY = gp.tileSize;
        int frameWidth = gp.tileSize * 8;
        int frameHeight = gp.tileSize * 10;
        drawsubWindow(frameX, frameY, frameWidth, frameHeight);

        switch(subState){
            case 0 -> options_top(frameX, frameY);
            case 1 -> option_fullScreenNotification(frameX, frameY);
            case 2 -> option_Control(frameX, frameY);
            case 3 -> option_EndGameConfirmation(frameX, frameY);
        }

        gp.keyH.enterPressed = false;
    }

    public void options_top(int frameX, int frameY){

        int textX;
        int textY;

        //Title
        String text = "Options";
        textX = getXforCenteredText(text);
        textY = frameY + gp.tileSize;
        g2.drawString(text, textX, textY);

        //Full Screen On/Off
        textX = frameX + gp.tileSize/2;
        textY += gp.tileSize*1.5;
        g2.drawString("Full Screen", textX, textY);
        if(commandNum == 0){
            g2.drawString(">", textX - 25, textY);
            if(gp.keyH.enterPressed == true){
                if(gp.fullScreenOn == false){
                    gp.fullScreenOn = true;
                }else if(gp.fullScreenOn == true){
                    gp.fullScreenOn = false;
                }
                subState = 1;
            }
        }

        //Music
        textY += gp.tileSize;
        g2.drawString("Music", textX, textY);
        if(commandNum == 1){
            g2.drawString(">", textX - 25, textY);
        }


        //Sound Effect
        textY += gp.tileSize;
        g2.drawString("Sound Effect", textX, textY);
        if(commandNum == 2){
            g2.drawString(">", textX - 25, textY);
        }


        //Control
        textY += gp.tileSize;
        g2.drawString("Control", textX, textY);
        if(commandNum == 3){
            g2.drawString(">", textX - 25, textY);
            if(gp.keyH.enterPressed == true){
                subState = 2;
                commandNum = 0;
            }
        }


        //End Game
        textY += gp.tileSize;
        g2.drawString("End Game", textX, textY);
        if(commandNum == 4){
            g2.drawString(">", textX - 25, textY);
            if(gp.keyH.enterPressed == true){
                subState = 3;
                commandNum = 0;
            }
        }


        //Back
        textY += gp.tileSize*2;
        g2.drawString("Back", textX, textY);
        if(commandNum == 5){
            g2.drawString(">", textX - 25, textY);
            if(gp.keyH.enterPressed == true){
                gp.gameState = gp.playState;
                commandNum = 0;
            }
        }

        //Full screen check box
        textX = frameX + gp.tileSize * 5;
        textY = frameY + gp.tileSize * 2 + 5;
        g2.drawRect(textX, textY, 24, 24);
        if(gp.fullScreenOn == true){
            g2.fillRect(textX, textY, 24, 24);
        }

        //Music Volume
        textY += gp.tileSize;
        g2.drawRect(textX, textY, 160, 24); //160/5 = 32
        int volumeWidth = 32 * gp.music.volumeScale;
        g2.fillRect(textX, textY, volumeWidth, 24);

        //Sound Effect
        textY += gp.tileSize;
        g2.drawRect(textX, textY, 160, 24);
        volumeWidth = 32 * gp.se.volumeScale;
        g2.fillRect(textX, textY, volumeWidth, 24);

        gp.config.saveConfig();

    }

    public void option_fullScreenNotification(int frameX, int frameY){
        int textX = frameX + gp.tileSize/2;
        int textY = frameY + gp.tileSize*3;

        currentDialog = "The change will take effect \nafter restarting the game.";

        for(String line: currentDialog.split("\n")){
            g2.drawString(line, textX, textY);
            textY+=40;
        }

        textY = frameY + gp.tileSize*9;
        g2.drawString("Back", textX, textY);
        if(commandNum == 0){
            g2.drawString(">", textX - 25, textY);
            if(gp.keyH.enterPressed == true){
                subState = 0;
            }
        }
    }

    public void option_Control(int frameX, int frameY){
        int textX;
        int textY;

        //Title
        String text = "Control";
        textX = getXforCenteredText(text);
        textY = frameY + gp.tileSize;
        g2.drawString(text, textX, textY);

        textX = frameX + gp.tileSize/2;
        textY += gp.tileSize;
        g2.drawString("Move", textX, textY); textY +=gp.tileSize;
        g2.drawString("Confirm", textX, textY); textY +=gp.tileSize;
        g2.drawString("Attack/Continue", textX, textY); textY +=gp.tileSize;
        g2.drawString("Shoot/Cast", textX, textY); textY +=gp.tileSize;
        g2.drawString("Character Screen", textX, textY); textY +=gp.tileSize;
        g2.drawString("Pause", textX, textY); textY +=gp.tileSize;
        g2.drawString("Options", textX, textY);

        textX = frameX + gp.tileSize*6;
        textY = frameY + gp.tileSize*2;
        g2.drawString("WASD", textX, textY); textY +=gp.tileSize;
        g2.drawString("ENTER", textX, textY); textY +=gp.tileSize;
        g2.drawString("SPACE", textX, textY); textY +=gp.tileSize;
        g2.drawString("F", textX, textY); textY +=gp.tileSize;
        g2.drawString("C", textX, textY); textY +=gp.tileSize;
        g2.drawString("P", textX, textY); textY +=gp.tileSize;
        g2.drawString("ESC", textX, textY);

        //Back
        textX = frameX + gp.tileSize/2;
        textY = frameY + gp.tileSize * 9;
        g2.drawString("Back", textX, textY);
        if(commandNum == 0){
            g2.drawString(">", textX - 25, textY);
            if(gp.keyH.enterPressed == true){
                subState = 0;
                commandNum = 3;
            }
        }
    }

    public void option_EndGameConfirmation(int frameX, int frameY){
        int textX = frameX + gp.tileSize/2;
        int textY = frameY + gp.tileSize * 3;

        currentDialog = "Quit the game and return \nto the title screen?";
        for(String line:currentDialog.split("\n")){
            g2.drawString(line, textX, textY);
            textY += 40;
        }

        String text = "Yes";
        textX = getXforCenteredText(text);
        textY += gp.tileSize*3;
        g2.drawString(text, textX, textY);
        if(commandNum == 0){
            g2.drawString(">", textX - 25, textY);
            if(gp.keyH.enterPressed == true){
                subState = 0;
                gp.gameState = gp.titleState;
                gp.ui.titleSelectState = 0;
                gp.stopMusic();
            }
        }

        text = "No";
        textX = getXforCenteredText(text);
        textY += gp.tileSize;
        g2.drawString(text, textX, textY);
        if(commandNum == 1){
            g2.drawString(">", textX - 25, textY);
            if(gp.keyH.enterPressed == true){
                subState = 0;
                commandNum = 4;
            }
        }
    }
    
    public int getItemIndexOnSlot(){
        int itemIndex = slotCol + (slotRow*5);
        return itemIndex;
    }

    //Style of Dialogue
    public void drawsubWindow(int x, int y, int width , int height){
        
        Color c = new Color(0,0,0,200);
        g2.setColor(c);
        g2.fillRoundRect(x, y, width, height, 35, 30);

        c = new Color(255,255,255);
        g2.setColor(c);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(x, y, width, height, 25, 20);
    }

    //Center Text
    public int getXforCenteredText(String text){
        int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth/2 - length/2;
        return x;
    }

    public int getXforAllRightText(String text, int tailX){
        
        int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = tailX - length;
        return x;
    }
}
