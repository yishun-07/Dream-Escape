package monsters;

import entity.Entity;
import java.util.Random;
import main.GamePanel;
import object.DullDagger;
import object.HealingPotion;
import object.Heart;
import object.LegendSword;
import object.PlateArmor;
import object.UltraBow;
import object.WhisperPoison;

public class Whisper extends Entity{

    GamePanel gp;

    public Whisper(GamePanel gp){
        super(gp);

        this.gp = gp;

        type = type_monster;
        name = "Whisper";
        speed = 1;
        maxLife = 5;
        life = maxLife;
        attack = 2;
        defense = 0;
        projectile = new WhisperPoison(gp);

        solidArea.x = 0;
        solidArea.y = 0;
        solidArea.width = 48;
        solidArea.height = 48;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
    }

    public void getImage(){
        left1 = setup("/Images/Monster/Whisper/Left",gp.tileSize,gp.tileSize);
        right1 = setup("/Images/Monster/Whisper/Right",gp.tileSize,gp.tileSize);
        left2 = setup("/Images/Monster/Whisper/Left",gp.tileSize,gp.tileSize);
        right2 = setup("/Images/Monster/Whisper/Right",gp.tileSize,gp.tileSize);
        down1 = setup("/Images/Monster/Whisper/Left",gp.tileSize,gp.tileSize);
        up1 = setup("/Images/Monster/Whisper/Right",gp.tileSize,gp.tileSize);
        down2 = setup("/Images/Monster/Whisper/Left",gp.tileSize,gp.tileSize);
        up2 = setup("/Images/Monster/Whisper/Right",gp.tileSize,gp.tileSize);
    }

    @Override
    public void setAction(){
        actionLockCounter ++;
        if(actionLockCounter == 120){
            Random random = new Random();
            int i = random.nextInt(100)+1;
            if(i <= 25){
                direction = "up";
            }
            if(i > 25 && i <= 50){
                direction = "down";
            }
            if(i > 50 && i <= 75){
                direction = "left";
            }
            if(i >75 && i <= 100){
                direction = "right";
            }
            actionLockCounter = 0;
        }
        int i = new Random().nextInt(100) + 1;
        if(i > 99 && projectile.alive == false && shotAvailableCounter == 30){
            projectile.set(worldX,worldY,direction,true,this);
            gp.projectileList.add(projectile);
            shotAvailableCounter = 0;
        }
    }
    public void damageReaction(){
        actionLockCounter = 0;
        switch(gp.player.direction){
            case "up" -> {direction = "down";}
            case "down" -> {direction = "up";}
            case "left" -> {direction = "right";}
            case "right" -> {direction = "left";}
        }
    }
    public void checkDrop(){

        //Cast a die
        int i = new Random().nextInt(100)+1;
        if(i < 40){
            dropItem(new Heart(gp));
        }if(i >= 40 && i < 80){
            dropItem(new HealingPotion(gp));
        }if(i >= 80 && i < 90){
            switch(gp.player.playerClass){
                case "Warrior" -> dropItem(new LegendSword(gp));
                case "Assasin" -> dropItem(new DullDagger(gp));
                case "Archer" -> dropItem(new UltraBow(gp));
            }
        }if(i >= 90 && i < 100){
            dropItem(new PlateArmor(gp));
        }
    }
}
