package main;

import entity.NPC_Boy;
import monsters.Whisper;
import object.Chest;
import object.HealingPotion;
import object.Heart;
import object.Key;
import object.LegendSword;
import object.UltraBow;

public class AssestSetter {
    GamePanel gp;

    public AssestSetter(GamePanel gp) {
        this.gp = gp;
    }

    public void setObject(){
        int i = 0;
        gp.obj[i] = new Key(gp);
        gp.obj[i].worldX = 58 * gp.tileSize;
        gp.obj[i].worldY = 18 * gp.tileSize;
        i++;

        gp.obj[i] = new Key(gp);
        gp.obj[i].worldX = 8 * gp.tileSize;
        gp.obj[i].worldY = 5 * gp.tileSize;
        i++;

        gp.obj[i] = new Chest(gp);
        gp.obj[i].worldX = 23 * gp.tileSize;
        gp.obj[i].worldY = 10 * gp.tileSize;
        i++;

        gp.obj[i] = new Chest(gp);
        gp.obj[i].worldX = 15 * gp.tileSize;
        gp.obj[i].worldY = 5 * gp.tileSize;
        i++;

        gp.obj[i] = new HealingPotion(gp);
        gp.obj[i].worldX = 20 * gp.tileSize;
        gp.obj[i].worldY =  6* gp.tileSize;
        i++;

        gp.obj[i] = new Heart(gp);
        gp.obj[i].worldX = 15 * gp.tileSize;
        gp.obj[i].worldY = 20 * gp.tileSize;
        i++;

        if(null != gp.player.playerClass)switch (gp.player.playerClass) {
            case "Warrior" -> {
                gp.obj[i] = new LegendSword(gp);
                gp.obj[i].worldX = 68 * gp.tileSize;
                gp.obj[i].worldY = 30 * gp.tileSize;
                i++;
            }
            case "Assassin" -> {
                gp.obj[i] = new LegendSword(gp);
                gp.obj[i].worldX = 30 * gp.tileSize;
                gp.obj[i].worldY = 69 * gp.tileSize;
                i++;
            }
            case "Archer" -> {
                gp.obj[i] = new UltraBow(gp);
                gp.obj[i].worldX = 40 * gp.tileSize;
                gp.obj[i].worldY = 40 * gp.tileSize;
            }
            default -> {
            }
        }

    }

    public void setNPC(){
        gp.npc[0] = new NPC_Boy(gp);
        gp.npc[0].worldX = gp.tileSize * 36;
        gp.npc[0].worldY = gp.tileSize * 6;
    }

    public void setMonster(){

        int i = 0;

        gp.monster[i] = new Whisper(gp);
        gp.monster[i].worldX = gp.tileSize * 30;
        gp.monster[i].worldY = gp.tileSize * 22;
        i++;

        gp.monster[i] = new Whisper(gp);
        gp.monster[i].worldX = gp.tileSize * 35;
        gp.monster[i].worldY = gp.tileSize * 26;
        i++;

        gp.monster[i] = new Whisper(gp);
        gp.monster[i].worldX = gp.tileSize * 37;
        gp.monster[i].worldY = gp.tileSize * 30;
        i++;

        gp.monster[i] = new Whisper(gp);
        gp.monster[i].worldX = gp.tileSize * 33;
        gp.monster[i].worldY = gp.tileSize * 30;
        i++;

        gp.monster[i] = new Whisper(gp);
        gp.monster[i].worldX = gp.tileSize * 45;
        gp.monster[i].worldY = gp.tileSize * 28;
        i++;

        gp.monster[i] = new Whisper(gp);
        gp.monster[i].worldX = gp.tileSize * 54;
        gp.monster[i].worldY = gp.tileSize * 30;
        i++;
    }
}
