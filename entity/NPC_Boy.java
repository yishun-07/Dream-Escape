package entity;

import java.awt.Rectangle;
import main.GamePanel;

public class NPC_Boy extends Entity{
    public NPC_Boy(GamePanel gp){
        super(gp);
        direction = "down";
        // speed = 2;
        
        solidArea = new Rectangle();
        int border = gp.tileSize / 48;  // 1px for 48px tiles
        solidArea.x = border;
        solidArea.width = gp.tileSize - 2 * border;
        solidArea.y = border;
        solidArea.height = gp.tileSize - 2 * border;

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
        setDialogue();
        

    }
    public void getImage(){
        up1 = setup("/Images/NPC/Back_Walk1",gp.tileSize,gp.tileSize);
        up2 = setup("/Images/NPC/Back_Walk1",gp.tileSize,gp.tileSize);
        left1 = setup("/Images/NPC/Left_Still",gp.tileSize,gp.tileSize);
        left2 = setup("/Images/NPC/Left_Still",gp.tileSize,gp.tileSize);
        right1 = setup("/Images/NPC/Right_Still",gp.tileSize,gp.tileSize);
        right2 = setup("/Images/NPC/Right_Still",gp.tileSize,gp.tileSize);
        down1 = setup("/Images/NPC/Walk1",gp.tileSize,gp.tileSize);
        down2 = setup("/Images/NPC/Walk1",gp.tileSize,gp.tileSize);
    }

    public void setDialogue(){
        dialogues[0] = "You have woke up, have you?";
        dialogues[1] = "Tell me your name.";
        dialogues[2] = "You don't remember? Seems \nlike you have lost your \nmemory...";
        dialogues[3] = "...";
        dialogues[4] = "I found you on the south \nforest. Maybe you can find \nsome clues of your memory \nthere...";
        dialogues[5] = "While you are out there, \nwould you mind defeat some \n'Whisper' for me?";
    }

    // public void setAction(){
    //     actionLockCounter ++;
    //     if(actionLockCounter == 120){
    //         Random random = new Random();
    //         int i = random.nextInt(100)+1;
    //         if(i <= 25){
    //             direction = "up";
    //         }
    //         if(i > 25 && i <= 50){
    //             direction = "down";
    //         }
    //         if(i > 50 && i <= 75){
    //             direction = "left";
    //         }
    //         if(i >75 && i <= 100){
    //             direction = "right";
    //         }
    //         actionLockCounter = 0;
    //     }
        
    // }
    
    public void speak(){
        super.speak();
    }
}
