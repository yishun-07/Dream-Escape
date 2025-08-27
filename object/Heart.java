package object;

import entity.Entity;
import main.GamePanel;

public class Heart extends Entity {

    GamePanel gp;

    public Heart(GamePanel gp){
        super(gp);
        this.gp = gp;

        type = type_pickUp;
        name = "Heart";
        value = 2;
        down1 = setup("/Images/Objects/full_heart",gp.tileSize,gp.tileSize);
        image1 = setup("/Images/Objects/empty_heart",gp.tileSize,gp.tileSize);
        image2 = setup("/Images/Objects/half_heart",gp.tileSize,gp.tileSize);
        image3 = setup("/Images/Objects/full_heart",gp.tileSize,gp.tileSize);
    }

    @Override
    public void use(Entity entity){

        if(gp.player.life < gp.player.maxLife){
            gp.ui.addMessage("HP restored: " + value);
            entity.life += value;
        }if (gp.player.life > gp.player.maxLife){
            gp.player.life = gp.player.maxLife;
        }
        

    }
}
 