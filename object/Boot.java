package object;

import entity.Entity;
import main.GamePanel;

public class Boot extends Entity {

    public Boot(GamePanel gp){
        super(gp);
        name = "Boot";
        down1 = setup("/Images/Objects/SpeedBoot",gp.tileSize*2/3,gp.tileSize*2/3);
    }
}
