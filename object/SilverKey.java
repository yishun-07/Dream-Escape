package object;

import entity.Entity;
import main.GamePanel;

public class SilverKey extends Entity{
    public SilverKey(GamePanel gp){
        super(gp);
        name = "??? Key";
        down1 = setup("/Images/Objects/Silver Key",gp.tileSize,gp.tileSize);
        description = "[" + name + "]\nUnknown";
    }
}
