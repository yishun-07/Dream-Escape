package main;

public class EventHandler {
    GamePanel gp;
    EventRect eventRect [][];
    int previousEventX , previousEventY;
    boolean canTouchEvent = true;
    public EventHandler(GamePanel gp){
        this.gp = gp;

        eventRect = new EventRect[gp.maxWorldCol][gp.maxWorldRow];
        int col = 0;
        int row = 0;
        while (col < gp.maxWorldCol && row < gp.maxWorldRow){
            eventRect[col][row] = new EventRect();
            eventRect[col][row].x = 0;
            eventRect[col][row].y = 0;
            eventRect[col][row].width = 48;
            eventRect[col][row].height = 48;
            eventRect[col][row].eventRectDefaultX = eventRect[col][row].x;
            eventRect[col][row].eventRectDefaultY = eventRect[col][row].y;
            col++;
            if(col == gp.maxWorldCol){
                row++;
                col = 0;
            }
        }
    }

    public void checkEvent(){

        int xDistance = Math.abs(gp.player.worldX - previousEventX);
        int yDistance = Math.abs(gp.player.worldY - previousEventY);
        int distance = Math.max(xDistance, yDistance);
        if(distance > gp.tileSize){
            canTouchEvent = true;
        }
        if(canTouchEvent == true){
            if(hit(23,9,"any") == true){damagePit(gp.dialogueState);}
            if(hit(23, 5, "up") == true){healingPool(gp.dialogueState);}
        }
    }
    public boolean hit(int col, int row, String reqDirection){
        boolean hit = false;

        gp.player.solidArea.x = gp.player.worldX +gp.player.solidArea.x;
        gp.player.solidArea.y = gp.player.worldY +gp.player.solidArea.y;
        eventRect[col][row].x = col * gp.tileSize + eventRect[col][row].x;
        eventRect[col][row].y = row * gp.tileSize + eventRect[col][row].y;

        if(gp.player.solidArea.intersects(eventRect[col][row])){
            if(gp.player.direction.contentEquals(reqDirection)|| reqDirection.contentEquals("any")){
                hit = true;

                previousEventX = gp.player.worldX;
                previousEventY = gp.player.worldY;
            }
        }

        gp.player.solidArea.x = gp.player.solidAreaDefaultX;
        gp.player.solidArea.y = gp.player.solidAreaDefaultY;
        eventRect[col][row].x = eventRect[col][row].eventRectDefaultX;
        eventRect[col][row].y = eventRect[col][row].eventRectDefaultY;

        return hit;
    }
    public void damagePit(int gameState){
        gp.gameState = gameState;
        gp.soundEffect(5);
        gp.ui.currentDialog = "You fall into a pit!";
        gp.player.life -= 1;
        canTouchEvent = false;
    }
    public void healingPool(int gameState){

        if(gp.keyH.spacePressed == true){
            gp.gameState = gameState;
            gp.player.attackCancelled = true;
            if(gp.player.life < gp.player.maxLife && gp.player.stamina < gp.player.maxStamina){
                gp.ui.currentDialog = "You drink the water. Your health and stamina has been recovered.";
                gp.player.life = gp.player.maxLife;
                gp.player.stamina = gp.player.maxStamina;
            }else if (gp.player.life >= gp.player.maxLife && gp.player.stamina >= gp.player.maxStamina){
                gp.ui.currentDialog = "Your health and stamina is fully recovered.";
            }
            gp.eSetter.setMonster();
            // gp.saveLoad.save();
        }
    }
}
