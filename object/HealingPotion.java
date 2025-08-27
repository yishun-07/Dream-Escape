package object;

import entity.Entity;
import main.GamePanel;

public class HealingPotion extends Entity{

    GamePanel gp;
    int value = 3;

    public HealingPotion(GamePanel gp){
        super(gp);
        this.gp = gp;

        type = type_consumable;
        name = "Healing Potion";
        down1 = setup("/Images/Objects/Healing Potion",gp.tileSize,gp.tileSize);
        description = "[Healing Potion]\n Recover 3 HP";
    }

    public void use(Entity entity){

        gp.gameState = gp.dialogueState;
        gp.ui.currentDialog = "You drink the " + name + "!\n" + "Your wounds are healed.";
        entity.life += value;

        if(gp.player.life > gp.player.maxLife){
            gp.player.life = gp.player.maxLife;
        }
        if(gp.player.life == gp.player.maxLife){
            gp.gameState = gp.dialogueState;
            gp.ui.currentDialog = "Your HP is full.";
        }
    }
}
