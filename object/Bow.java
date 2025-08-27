package object;

import entity.Entity;
import main.GamePanel;

public class Bow extends Entity{
    public Bow(GamePanel gp){
        super(gp);

        type = type_bow;
        name = "Basic Bow";
        down1 = setup("/Images/Objects/Bow",gp.tileSize,gp.tileSize);
        attackValue = 2;
        description = "[" + name + "]\nA normal bow";
        attackArea.width = 96;
        attackArea.height = 96;
    }   
}
