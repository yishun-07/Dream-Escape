package object;

import entity.Entity;
import main.GamePanel;

public class LongAxe extends Entity{
    public LongAxe(GamePanel gp){
        super(gp);

        type = type_axe;
        name = "Basic Long Axe";
        down1 = setup("/Images/Objects/BasicLongAxe", gp.tileSize,gp.tileSize);
        attackValue = 2;
        description = "[" + name + "]\nIt seems blunt.";
        attackArea.width = 36;
        attackArea.height = 36;
    }
}
