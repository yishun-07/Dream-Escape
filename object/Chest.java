package object;

import entity.Entity;
import main.GamePanel;

public class Chest extends Entity{

    GamePanel gp;

    public Chest(GamePanel gp){
        super(gp);
        this.gp = gp;
        
        name = "Chest";
        down1 = setup("/Images/Objects/Chest",gp.tileSize,gp.tileSize);
        collision = true;
    }
}
