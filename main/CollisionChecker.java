package main;

import entity.Entity;

public class CollisionChecker {
    GamePanel gp;

    public CollisionChecker(GamePanel gp){
        this.gp = gp;
        
    } 

    public void checkTile(Entity entity){
        int entityLeftWorldX = entity.worldX + entity.solidArea.x;
        int entityRightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width;
        int entityTopWorldY = entity.worldY + entity.solidArea.y;
        int entityBottomWorldY = entity.worldY + entity.solidArea.y + entity.solidArea.height;

        int entityLeftCol = entityLeftWorldX/gp.tileSize;
        int entityRightCol = entityRightWorldX/gp.tileSize;
        int entityTopRow = entityTopWorldY/gp.tileSize;
        int entityBottomRow = entityBottomWorldY/gp.tileSize;

        int tileNum1, tileNum2;

        switch(entity.direction){
            case "up" -> {
                entityTopRow = ( entityTopWorldY - entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true){
                    entity.collisionOn = true;
                }
            }
            case "down" -> {
                entityBottomRow = (entityBottomWorldY + entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true){
                    entity.collisionOn = true;
                }
            }
            case "left" -> {
                entityLeftCol = (entityLeftWorldX - entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true){
                    entity.collisionOn = true;
                }
            }
            case "right" -> {
                entityRightCol = (entityRightWorldX + entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true){
                    entity.collisionOn = true;
                }
            }
        }
    }
    public int checkObject(Entity entity, boolean player){
            int index = 999;

        for (int i = 0; i < gp.obj.length; i++) {

            if(gp.obj[i] != null){
                entity.solidArea.x = entity.worldX + entity.solidAreaDefaultX;
                entity.solidArea.y = entity.worldY + entity.solidAreaDefaultY;
                
                gp.obj[i].solidArea.x = gp.obj[i].worldX + gp.obj[i].solidAreaDefaultX;
                gp.obj[i].solidArea.y = gp.obj[i].worldY + gp.obj[i].solidAreaDefaultY;

                switch(entity.direction){
                    case "up" -> {
                        entity.solidArea.y -= entity.speed; 
                    }
                    case "down" -> {
                        entity.solidArea.y += entity.speed;
                    }
                    case "left" -> {
                        entity.solidArea.x -= entity.speed;
                    }
                    case "right" -> {
                        entity.solidArea.x += entity.speed;
                    }
                }
                if (entity.solidArea.intersects(gp.obj[i].solidArea)){
                    if(gp.obj[i].collision == true){
                        entity.collisionOn = true;
                    }
                    if(player == true){
                        index = i;
                    }
                }
                entity.solidArea.x = entity.solidAreaDefaultX;
                entity.solidArea.y = entity.solidAreaDefaultY;
                gp.obj[i].solidArea.x = gp.obj[i].solidAreaDefaultX;
                gp.obj[i].solidArea.y = gp.obj[i].solidAreaDefaultY;
            }
            
        }

            return index;
        }
    public int checkEntity(Entity entity, Entity[] target){
        int index = 999;

        for (int i = 0; i < target.length; i++) {
            if (target[i] != null) {
                // Build rectangles for current positions
                int eX = entity.worldX + entity.solidAreaDefaultX;
                int eY = entity.worldY + entity.solidAreaDefaultY;
                int eW = entity.solidArea.width;
                int eH = entity.solidArea.height;

                int tX = target[i].worldX + target[i].solidAreaDefaultX;
                int tY = target[i].worldY + target[i].solidAreaDefaultY;
                int tW = target[i].solidArea.width;
                int tH = target[i].solidArea.height;

                // projected entity rectangle after movement
                int peX = eX;
                int peY = eY;

                switch(entity.direction){
                    case "up" -> peY -= entity.speed;
                    case "down" -> peY += entity.speed;
                    case "left" -> peX -= entity.speed;
                    case "right" -> peX += entity.speed;
                }

                // (Optional) if you have target movement info and want to consider target's projected rect,
                // compute ptX/ptY the same way from target[i].direction and target[i].speed.
                // For now we use target's current position (works well when you process player first).

                // compute overlap area function (non-negative)
                java.util.function.BiFunction<int[], int[], Integer> overlapArea = (a, b) -> {
                    int ax = a[0], ay = a[1], aw = a[2], ah = a[3];
                    int bx = b[0], by = b[1], bw = b[2], bh = b[3];
                    int overlapW = Math.min(ax+aw, bx+bw) - Math.max(ax, bx);
                    int overlapH = Math.min(ay+ah, by+bh) - Math.max(ay, by);
                    if (overlapW > 0 && overlapH > 0) return overlapW * overlapH;
                    return 0;
                };

                int[] curE = new int[]{eX, eY, eW, eH};
                int[] projE = new int[]{peX, peY, eW, eH};
                int[] tar  = new int[]{tX, tY, tW, tH};

                int areaBefore = overlapArea.apply(curE, tar);
                int areaAfter  = overlapArea.apply(projE, tar);

                // If projected intersects target (areaAfter > 0) and movement increases overlap,
                // then it's a real push-into collision -> block.
                if (areaAfter > 0 && areaAfter > areaBefore) {
                    if (target[i] != entity) {
                        entity.collisionOn = true;
                        index = i;
                    }
                } else {
                    // If areaAfter > 0 but areaAfter == areaBefore, it means sliding along or same overlap;
                    // usually we don't block (lets them separate). If you want stricter behavior, change here.
                    if (areaAfter > 0 && areaAfter == areaBefore) {
                        // optional: treat as collision if you prefer strict blocking
                        entity.collisionOn = true;
                        index = i;
                    } else if (areaAfter == 0 && areaBefore > 0) {
                        // moving away: allow separation (do nothing)
                        index = i; // you may still want the index for interaction handling
                    } else if (areaAfter > 0 && areaBefore == 0) {
                        // moving into target from non-overlap -> areaAfter>areaBefore so handled above
                    }
                }
            }
        }
        return index;
    }


    public boolean checkPlayer(Entity entity){
        boolean contactPlayer = false;
        entity.solidArea.x = entity.worldX + entity.solidAreaDefaultX;
        entity.solidArea.y = entity.worldY + entity.solidAreaDefaultY;
        
        gp.player.solidArea.x = gp.player.worldX + gp.player.solidAreaDefaultX;
        gp.player.solidArea.y = gp.player.worldY + gp.player.solidAreaDefaultY;

        switch(entity.direction){
            case "up" -> {
                entity.solidArea.y -= entity.speed;
            }
            case "down" -> {
                entity.solidArea.y += entity.speed;
            }
            case "left" -> {
                entity.solidArea.x -= entity.speed;
            }
            case "right" -> {
                entity.solidArea.x += entity.speed;
            }
        }
        if (entity.solidArea.intersects(gp.player.solidArea)){
            entity.collisionOn = true;
            contactPlayer = true;
        }
        entity.solidArea.x = entity.solidAreaDefaultX;
        entity.solidArea.y = entity.solidAreaDefaultY;
        gp.player.solidArea.x = gp.player.solidAreaDefaultX;
        gp.player.solidArea.y = gp.player.solidAreaDefaultY;

        return contactPlayer;
    }

}
