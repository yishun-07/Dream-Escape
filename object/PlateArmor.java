package object;

import entity.Entity;
import main.GamePanel;

public class PlateArmor extends Entity{
    public PlateArmor(GamePanel gp){
        super(gp);

        type = type_armor;
        name = "Plate Armor";
        down1 = setup("/Images/Objects/PlateArmor", gp.tileSize, gp.tileSize);
        defenseValue = 1;
        description = "[" + name + "]\nThere are some cuts on it.";
    }
}
