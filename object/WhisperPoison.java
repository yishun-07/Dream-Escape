package object;

import entity.Projectile;
import main.GamePanel;

public class WhisperPoison extends Projectile{
    GamePanel gp;
    public WhisperPoison(GamePanel gp){
        super(gp);
        this.gp = gp;

        name = "Poison";
        speed = 8;
        maxLife = 80;
        life = maxLife;
        attack = 2;
        useCost = 1;
        alive = false;
        getImage();
    }

    public void getImage(){
        up1 = setup("/Images/projectile/WhisperPoison",gp.tileSize,gp.tileSize);
        up2 = setup("/Images/projectile/WhisperPoison",gp.tileSize,gp.tileSize);
        down1 = setup("/Images/projectile/WhisperPoison",gp.tileSize,gp.tileSize);
        down2 = setup("/Images/projectile/WhisperPoison",gp.tileSize,gp.tileSize);
        left1 = setup("/Images/projectile/WhisperPoison",gp.tileSize,gp.tileSize);
        left2 = setup("/Images/projectile/WhisperPoison",gp.tileSize,gp.tileSize);
        right1 = setup("/Images/projectile/WhisperPoison",gp.tileSize,gp.tileSize);
        right2 = setup("/Images/projectile/WhisperPoison",gp.tileSize,gp.tileSize);
    }
}
