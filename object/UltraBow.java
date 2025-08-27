package object;

import entity.Entity;
import main.GamePanel;

public class UltraBow extends Entity{
    public UltraBow(GamePanel gp){
        super(gp);
        
        type = type_bow;
        name = "Ultra Bow";
        down1 = setup("/Images/Objects/Ultra Bow", gp.tileSize, gp.tileSize);
        attackValue = 6;
        description = "[" + name + "]\nA perfect bow.";
        attackArea.width = 80;
        attackArea.height = 80;
    }
}
