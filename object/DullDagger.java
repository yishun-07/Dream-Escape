package object;
import entity.Entity;
import main.GamePanel;

public class DullDagger extends Entity{
    public DullDagger(GamePanel gp){
        super(gp);

        type = type_dagger;
        name = "Dull Dagger";
        down1 = setup("/Images/Objects/Dull Dagger", gp.tileSize, gp.tileSize);
        attackValue = 2;
        description = "[" + name + "]\nThis dagger doesn't look sharp.";
        attackArea.width = 48;
        attackArea.height = 48;
    }

}
