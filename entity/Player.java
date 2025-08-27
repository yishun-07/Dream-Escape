package entity;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import main.GamePanel;
import main.KeyHandler;
import object.Arrow;
import object.Bow;
import object.DullDagger;
import object.LongAxe;
import object.PlateArmor;
import object.SilverKey;

public class Player extends Entity {

    KeyHandler keyH;
    public final int screenX;
    public final int screenY;
    public String playerClass;
    public int hasKey = 0;
    boolean moving = true;
    int standCounter = 0;
    int pixelCounter = 0;
    public boolean attackCancelled = false;
    public ArrayList<Entity> inventory = new ArrayList<>();
    public final int maxInventorySize = 20;

    private int lastValidX;
    private int lastValidY;
    private boolean needsPositionCorrection = false;

    public Player(GamePanel gp, KeyHandler keyH) {
        super(gp);
        this.keyH = keyH;

        screenX = gp.screenWidth/2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);

        solidArea = new Rectangle();
        int border = gp.tileSize / 48;  // 1px for 48px tiles
        solidArea.x = border;
        solidArea.width = gp.tileSize - 2 * border;
        solidArea.y = border;
        solidArea.height = gp.tileSize - 2 * border;
        // solidArea.x = 10;
        // solidArea.y = 10;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        // solidArea.width = 37;
        // solidArea.height = 37;

        // attackArea.width = 36;
        // attackArea.height = 36;
        System.out.println("Player constructor started");
        setDefaultValues();
        System.out.println("Player constructor finished");

        getPlayerImage();
        getPlayerAttackImage();
        setItems();
    }

    public void setClass(){
        switch (gp.ui.commandNum) {
            case 0 -> {
                playerClass = "Warrior";
                maxLife = 8;
                life = maxLife;
                maxStamina = 10;
                stamina = maxStamina;
                currentWeapon = new LongAxe(gp);
                currentArmor = new PlateArmor(gp);
                attack = getAttack();
                defense = getDefense();
                attackSpeed = 1;
            }
            case 1 -> {
                playerClass = "Assassin";
                maxLife = 4;
                life = maxLife;
                maxStamina = 15;
                stamina = maxStamina;
                currentWeapon = new DullDagger(gp);
                currentArmor = new PlateArmor(gp);
                attack = getAttack();
                defense = getDefense();
                attackSpeed = (float) 0.8;
            }
            case 2 -> {
                playerClass = "Archer";
                maxLife = 6;
                life = maxLife;
                maxStamina = 10;
                stamina = maxStamina;
                currentWeapon = new Bow(gp);
                currentArmor = new PlateArmor(gp);
                projectile = new Arrow(gp);
                attack = getAttack();
                defense = getDefense();
                attackSpeed = (float)1.5;
            }
        }
        getPlayerAttackImage();
    }


    public void setDefaultValues() {
        setClass();
        worldX = gp.tileSize * 10;
        worldY = gp.tileSize * 5;
        speed = 4;
        direction = "down";
        
    }

    public void setDefaultPosition(){

        worldX = gp.tileSize * 10;
        worldY = gp.tileSize * 5;
        direction = "down";

    }

    public void restoreLifeAndStamina(){
        life = maxLife;
        stamina = maxStamina;
        invincible = false;
    }

    public void setItems(){
        inventory.clear();
        inventory.add(currentWeapon);
        inventory.add(currentArmor);
        inventory.add(new SilverKey(gp));
    }
    
    public int getAttack(){
        attackArea = currentWeapon.attackArea;
        return attack = currentWeapon.attackValue;
    }

    public int getDefense(){
        return defense = currentArmor.defenseValue;
    }

    public void getPlayerImage() {
        up1 = setup("/Images/player/Movements/Up Walk 1",gp.tileSize,gp.tileSize);
        up2 = setup("/Images/player/Movements/Up Walk 2",gp.tileSize,gp.tileSize);
        left1 = setup("/Images/player/Movements/Player Left",gp.tileSize,gp.tileSize);
        left2 = setup("/Images/player/Movements/Left Walk",gp.tileSize,gp.tileSize);
        right1 = setup("/Images/player/Movements/Player Right",gp.tileSize,gp.tileSize);
        right2 = setup("/Images/player/Movements/Right Walk",gp.tileSize,gp.tileSize);
        down1 = setup("/Images/player/Movements/Down Walk 1",gp.tileSize,gp.tileSize);
        down2 = setup("/Images/player/Movements/Down Walk 2",gp.tileSize,gp.tileSize);
    }

    public void getPlayerAttackImage(){
        if(currentWeapon.type == type_axe){
            attackUp1 = setup("/Images/player/Attacks/Axe Up 1",gp.tileSize,gp.tileSize);
            attackUp2 = setup("/Images/player/Attacks/Axe Up 2",gp.tileSize,gp.tileSize);
            attackDown1 = setup("/Images/player/Attacks/Axe Down 1",gp.tileSize,gp.tileSize);
            attackDown2 = setup("/Images/player/Attacks/Axe Down 2",gp.tileSize,gp.tileSize);
            attackLeft1 = setup("/Images/player/Attacks/Axe Left 1",gp.tileSize,gp.tileSize);
            attackLeft2 = setup("/Images/player/Attacks/Axe Left 2",gp.tileSize,gp.tileSize);
            attackRight1 = setup("/Images/player/Attacks/Axe Right 1",gp.tileSize,gp.tileSize);
            attackRight2 = setup("/Images/player/Attacks/Axe Right 2",gp.tileSize,gp.tileSize);
        }
        else if(currentWeapon.type == type_sword){
            attackUp1 = setup("/Images/player/Attacks/Axe Up 1",gp.tileSize,gp.tileSize);
            attackUp2 = setup("/Images/player/Attacks/Axe Up 2",gp.tileSize,gp.tileSize);
            attackDown1 = setup("/Images/player/Attacks/Sword Down 1",gp.tileSize,gp.tileSize);
            attackDown2 = setup("/Images/player/Attacks/Sword Down 2",gp.tileSize,gp.tileSize);
            attackLeft1 = setup("/Images/player/Attacks/Axe Left 1",gp.tileSize,gp.tileSize);
            attackLeft2 = setup("/Images/player/Attacks/Axe Left 2",gp.tileSize,gp.tileSize);
            attackRight1 = setup("/Images/player/Attacks/Axe Right 1",gp.tileSize,gp.tileSize);
            attackRight2 = setup("/Images/player/Attacks/Axe Right 2",gp.tileSize,gp.tileSize);
        }
        else if(currentWeapon.type == type_dagger){
            attackUp1 = setup("/Images/player/Attacks/Dagger Up 1",gp.tileSize,gp.tileSize);
            attackUp2 = setup("/Images/player/Attacks/Dagger Up 2",gp.tileSize,gp.tileSize);
            attackDown1 = setup("/Images/player/Attacks/Dagger Down 1",gp.tileSize,gp.tileSize);
            attackDown2 = setup("/Images/player/Attacks/Dagger Down 2",gp.tileSize,gp.tileSize);
            attackLeft1 = setup("/Images/player/Attacks/Dagger Left 1",gp.tileSize,gp.tileSize);
            attackLeft2 = setup("/Images/player/Attacks/Dagger Left 2",gp.tileSize,gp.tileSize);
            attackRight1 = setup("/Images/player/Attacks/Dagger Right 1",gp.tileSize,gp.tileSize);
            attackRight2 = setup("/Images/player/Attacks/Dagger Right 2",gp.tileSize,gp.tileSize);
        }
        else if(currentWeapon.type == type_bow){
            attackUp1 = setup("/Images/player/Attacks/Bow Up 1",gp.tileSize,gp.tileSize);
            attackUp2 = setup("/Images/player/Attacks/Bow Up 2",gp.tileSize,gp.tileSize);
            attackDown1 = setup("/Images/player/Attacks/Bow Down 1",gp.tileSize,gp.tileSize);
            attackDown2 = setup("/Images/player/Attacks/Bow Down 2",gp.tileSize,gp.tileSize);
            attackLeft1 = setup("/Images/player/Attacks/Bow Left 1",gp.tileSize,gp.tileSize);
            attackLeft2 = setup("/Images/player/Attacks/Bow Left 2",gp.tileSize,gp.tileSize);
            attackRight1 = setup("/Images/player/Attacks/Bow Right 1",gp.tileSize,gp.tileSize);
            attackRight2 = setup("/Images/player/Attacks/Bow Right 2",gp.tileSize,gp.tileSize);
        }
        
    }

    @Override
    // public void update() {

    //     if(attacking == true){
    //         attacking();
    //         return;
    //     }

    //     if(invincible == true){
    //         invincibleCounter ++;
    //         if(invincibleCounter > 60){
    //             invincible = false;
    //             invincibleCounter = 0;
    //         }
    //     }

    //     if(moving == true){
    //         if (keyH.spacePressed) {
    //             // Check for NPC interaction first (same as you did before)
    //             int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
    //             if (npcIndex != 999) {
    //                 // talk to NPC
    //                 gp.gameState = gp.dialogueState;
    //                 gp.npc[npcIndex].speak();
    //                 // consume the space press
    //                 gp.keyH.spacePressed = false;
    //             } else {
    //                 gp.eHandler.checkEvent();
    //                 if(keyH.spacePressed == true && attackCancelled == false){
    //                     gp.soundEffect(6);
    //                     attacking = true;
    //                     spriteCounter = 0;
    //                 }

    //                 attackCancelled = false;

    //                 // clear directional input so holding a key won't move immediately after attack
    //                 gp.keyH.upPressed = false;
    //                 gp.keyH.downPressed = false;
    //                 gp.keyH.leftPressed = false;
    //                 gp.keyH.rightPressed = false;

    //                 // consume the space press
    //                 gp.keyH.spacePressed = false;
    //             }

    //         }
    //         else if (keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true || keyH.spacePressed == true){
    //             if (keyH.upPressed) {
    //                 direction = "up";
    //             } else if (keyH.leftPressed) {
    //                 direction = "left";
    //             } else if (keyH.downPressed) {
    //                 direction = "down";
    //             } else if (keyH.rightPressed) {
    //                 direction = "right"; 
    //             }

    //             moving = false;
    //             pixelCounter = 0;

    //             collisionOn = false;
    //             gp.cChecker.checkTile(this);

    //             int objIndex = gp.cChecker.checkObject(this, true);
    //             pickupObject(objIndex);

    //             int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
    //             interactNPC(npcIndex);

    //             int monsIndex = gp.cChecker.checkEntity(this, gp.monster);
    //             contactMonster(monsIndex);

    //             gp.eHandler.checkEvent();

    //             gp.keyH.spacePressed = false;
    //         }
    //         else{
    //             standCounter ++;

    //             if(standCounter == 20){
    //                 spriteNum = 1;
    //                 standCounter = 0;
    //             }

    //         }   
    //     }
    //     if(moving == false){
    //         int prevWorldX = worldX;
    //         int prevWorldY = worldY;
            
    //         if (collisionOn == false && keyH.spacePressed == false){
    //             switch(direction){
    //                 case "up" -> worldY -= speed;
    //                 case "down" -> worldY += speed;
    //                 case "left" -> worldX -= speed;
    //                 case "right" -> worldX += speed;
    //             }
    //         }
            
    //         gp.keyH.spacePressed = false;

    //         spriteCounter++;
    //         if (spriteCounter > 12) {
    //             if (spriteNum == 1) {
    //                 spriteNum = 2;
    //             } else if (spriteNum == 2) {
    //                 spriteNum = 1;
    //             }
    //             spriteCounter = 0;
    //         }

    //         pixelCounter += speed;
    //         if(pixelCounter >= 48){
    //             moving =true;
    //             pixelCounter = 0;
    //         }
    //     }
    // }
    public void update() {
        if(attacking) {
            attacking();
            return;
        }

        if(invincible) {
            invincibleCounter++;
            if(invincibleCounter > 60) {
                invincible = false;
                invincibleCounter = 0;
            }
        }

        if(moving) {
            if (keyH.spacePressed) {
                int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
                if (npcIndex != 999) {
                    gp.gameState = gp.dialogueState;
                    gp.npc[npcIndex].speak();
                    gp.keyH.spacePressed = false;
                } else {
                    gp.eHandler.checkEvent();
                    if(!attackCancelled) {
                        switch (playerClass) {
                            case "Warrior", "Assassin" -> gp.soundEffect(6);
                            case "Archer" -> gp.soundEffect(7);
                        }
                        attacking = true;
                        spriteCounter = 0;
                    }
                    attackCancelled = false;
                    gp.keyH.upPressed = false;
                    gp.keyH.downPressed = false;
                    gp.keyH.leftPressed = false;
                    gp.keyH.rightPressed = false;
                    gp.keyH.spacePressed = false;
                }
            }
            else if (keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed) {
                if (keyH.upPressed) direction = "up";
                else if (keyH.leftPressed) direction = "left";
                else if (keyH.downPressed) direction = "down";
                else if (keyH.rightPressed) direction = "right"; 

                moving = false;
                pixelCounter = 0;
                collisionOn = false;
                
                // Pre-movement collision checks
                gp.cChecker.checkTile(this);
                gp.eHandler.checkEvent();
                
                int objIndex = gp.cChecker.checkObject(this, true);
                pickupObject(objIndex);

                int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
                interactNPC(npcIndex);

                int monsIndex = gp.cChecker.checkEntity(this, gp.monster);
                contactMonster(monsIndex);
                
                gp.keyH.spacePressed = false;
            }
            else {
                standCounter++;
                if(standCounter == 20) {
                    spriteNum = 1;
                    standCounter = 0;
                }
            }
            // if(playerClass == "Warrior"){
            //     if(gp.keyH.strongAttackPressed == true && 
            // }
            if(playerClass == "Archer"){
                if(gp.keyH.shotPressed == true && projectile.alive == false && shotAvailableCounter == 180
                        && projectile.haveStamina(this) == true){
                    //Set default coordinates, direction and user
                    projectile.set(worldX, worldY, direction, true, this);

                    projectile.substractStamina(this);

                    //Add it inot the list
                    gp.projectileList.add(projectile);

                    shotAvailableCounter = 0;

                    gp.soundEffect(8);
                    
                }
                if(shotAvailableCounter < 180){
                    shotAvailableCounter ++;
                }
                
            }
            if(life > maxLife){
                    life = maxLife;
                }
            if(life <= 0){
                    gp.gameState = gp.gameOverState;
                }
            // }else if(playerClass == "Warrior"){
            //     if(gp.keyH.strongAttackPressed == true && skillAvailableCounter == 180
            //             && skill.haveStamina(this) == true){

            //     }
            // }
            
        }
        else {
            int prevWorldX = worldX;
            int prevWorldY = worldY;
            
            // Move player if no collision
            if (!collisionOn && !keyH.spacePressed) {
                switch(direction) {
                    case "up" -> worldY -= speed;
                    case "down" -> worldY += speed;
                    case "left" -> worldX -= speed;
                    case "right" -> worldX += speed;
                }
            }
            
            // Check for collisions during movement
            collisionOn = false;
            gp.cChecker.checkTile(this);
            
            // Handle collisions by preventing further movement in that direction
            if (collisionOn) {
                // Instead of reverting, let the player stay in the overlapped position
                // But prevent further movement in this direction
                collisionOn = true;
                
                // Store the last valid tile-aligned position
                lastValidX = (prevWorldX / gp.tileSize) * gp.tileSize;
                lastValidY = (prevWorldY / gp.tileSize) * gp.tileSize;
            }

            // Update animation
            spriteCounter++;
            if (spriteCounter > 12) {
                spriteNum = (spriteNum == 1) ? 2 : 1;
                spriteCounter = 0;
            }

            // Track movement progress
            pixelCounter += speed;
            if (pixelCounter >= gp.tileSize) {
                // Snap to grid only if no collision occurred
                if (!collisionOn) {
                    worldX = (worldX / gp.tileSize) * gp.tileSize;
                    worldY = (worldY / gp.tileSize) * gp.tileSize;
                }
                moving = true;
                pixelCounter = 0;
            }
        }
    }

// Add these new fields to your Player class


    public void attacking(){
        spriteCounter ++;
        if (spriteCounter <= 20 * attackSpeed) {
            spriteNum = 1;
                
        }if(spriteCounter > 20 * attackSpeed && spriteCounter <= 40 * attackSpeed){
            spriteNum = 2;

            //Save the current worldX, worldY, solidArea
            int currentWorldX = worldX;
            int currentWorldY = worldY;
            int solidAreaWidth = solidArea.width;
            int solidAreaHeight = solidArea.height;

            //Adjust player's worldX/Y for the attackArea
            switch(direction){
                case "up" ->{worldY -= attackArea.height;}
                case "down" -> {worldY += attackArea.height;}
                case "left" -> {worldX -= attackArea.width;}
                case "right" -> {worldX += attackArea.width;}
            }

            //attackArea becomes solid area
            solidArea.width = attackArea.width + gp.tileSize;
            solidArea.height = attackArea.height + gp.tileSize;

            //Check monster collision
            int monsIndex = gp.cChecker.checkEntity(this, gp.monster);
            damageMonster(monsIndex, attack);

            //After checking collision, restire the original data
            worldX = currentWorldX;
            worldY = currentWorldY;
            solidArea.width = solidAreaWidth;
            solidArea.height = solidAreaHeight;
        }
        if(spriteCounter > 40 * attackSpeed){
            spriteNum = 1;
            spriteCounter = 0;
            attacking = false;
        }
    }

    public void pickupObject(int i){
        if(i != 999){

            //Pickup only item
            if(gp.obj[i].type == type_pickUp){
                gp.obj[i].use(this);
                gp.obj[i] = null;
            }
            //Inventory
            else{
                String text;

                if(inventory.size() != maxInventorySize){
                    inventory.add(gp.obj[i]);
                    gp.soundEffect(3);
                    text = gp.obj[i].name + " Obtained!";
                }
                else{
                    text = "Full Inventory";
                }
                gp.ui.addMessage(text);
                gp.obj[i] = null;
            }

            
            
        }
    }

    // public void interactEvent(int i){
    //     if(gp.keyH.spacePressed == true){
    //         if(i!=999){
    //             gp.gameState = gp.dialogueState;
    //             gp.eHandler.checkEvent(gp);
    //         }else{
    //             attacking= true;
    //         }
    //     }
    // }

    public void interactNPC(int i){
        if(gp.keyH.spacePressed == true){
            if(i != 999){
                attackCancelled = true;
                gp.gameState = gp.dialogueState;
                gp.npc[i].speak();
            }
        }
    }

    public void contactMonster(int i){
        if(i != 999){
            if(invincible == false && gp.monster[i].dying == false){
                gp.soundEffect(5);

                int damage = gp.monster[i].attack - defense;
                if(damage < 0){
                    damage = 0;
                }
                life -= damage;
                damageTaken += damage;

                if(damageTaken >= received){
                    defense += 1;
                    damageTaken = 0;
                    received *= 2;
                }
                invincible = true;
            }
            
        }
    }

    public void damageMonster(int i, int attack){
        if(i != 999){
            if(gp.monster[i].invincible == false){

                gp.soundEffect(4);

                int damage = attack - gp.monster[i].defense;
                if(damage < 0){
                    damage = 0;
                }
                gp.monster[i].life -= damage;
                gp.ui.addMessage(damage + " damage!");

                gp.monster[i].invincible = true;
                gp.monster[i].damageReaction();
                
                if(gp.monster[i].life <= 0){
                   gp.monster[i].dying = true;
                   gp.ui.addMessage("Killed " + gp.monster[i].name + "!");

                   if("Whisper".equals(gp.monster[i].name)){
                        whisperKilled += 1;
                        if(whisperKilled == 10){
                            gp.ui.addMessage("""
                                             Achievement Acquired!
                                             Damage + 1""");
                            attack += 1;
                        }
                   }
                   
                }
            }
            
            
        }
    }

    public void selectItem(){
        int itemIndex = gp.ui.getItemIndexOnSlot();
        if(itemIndex < inventory.size()){
            Entity selectedItem = inventory.get(itemIndex);

            if(selectedItem.type == type_axe || selectedItem.type == type_sword || selectedItem.type == type_bow){
                currentWeapon = selectedItem;
                attack = getAttack();
                getPlayerAttackImage();
            }
            if(selectedItem.type == type_armor){
                currentArmor = selectedItem;
                defense = getDefense();
            }
            if(selectedItem.type == type_consumable){
                selectedItem.use(this);
                inventory.remove(itemIndex);
            }
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        // g2.setColor(Color.white);
        // g2.fillRect(x, y, gp.tileSize, gp.tileSize);

        BufferedImage image = null;
        int drawX = screenX;
        int drawY = screenY;

        switch (direction) {
            case "up" -> {
                if(attacking) {
                    if (spriteNum == 1) image = attackUp1;
                    if (spriteNum == 2) image = attackUp2;
                } else {
                    if (spriteNum == 1) image = up1;
                    if (spriteNum == 2) image = up2;
                }
            }
            case "down" -> {
                if(attacking) {
                    if (spriteNum == 1) image = attackDown1;
                    if (spriteNum == 2) image = attackDown2;
                } else {
                    if (spriteNum == 1) image = down1;
                    if (spriteNum == 2) image = down2;
                }
            }
            case "left" -> {
                if(attacking) {
                    if (spriteNum == 1) image = attackLeft1;
                    if (spriteNum == 2) image = attackLeft2;
                } else {
                    if (spriteNum == 1) image = left1;
                    if (spriteNum == 2) image = left2;
                }
            }
            case "right" -> {
                if(attacking) {
                    if (spriteNum == 1) image = attackRight1;
                    if (spriteNum == 2) image = attackRight2;
                } else {
                    if (spriteNum == 1) image = right1;
                    if (spriteNum == 2) image = right2;
                }
            }
        }
        
        if(invincible == true){
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER,0.3f));
        }

        g2.drawImage(image, drawX, drawY, null);

        // //Player Hit Box
        // g2.setColor(Color.red);
        // g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width,solidArea.height);

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER,1.0f));

        //Debug
        // g2.setFont(press_start_2p);
        // g2.setFont(g2.getFont().deriveFont(26F));
        // g2.setColor(Color.white);
        // g2.drawString("Invincible: "+ invincibleCounter, 10, 400);
    }
}
