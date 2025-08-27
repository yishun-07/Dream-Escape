package object;

import entity.Entity;
import main.GamePanel;

public class LegendSword extends Entity{
    public LegendSword(GamePanel gp){
        super(gp);

        type = type_sword;
        name = "? Sword";
        down1 = setup("/Images/Objects/Legend Sword",gp.tileSize,gp.tileSize);
        attackValue = 5;
        description = "[" + name + "]\nAn ancient sword?";
        attackArea.width = 48;
        attackArea.height = 48;
    }   
}
