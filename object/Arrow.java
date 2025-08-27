package object;

import entity.Entity;
import entity.Projectile;
import main.GamePanel;

public class Arrow extends Projectile{
    GamePanel gp;
    public Arrow(GamePanel gp){
        super(gp);
        this.gp = gp;

        name = "Arrow";
        speed = 6;
        maxLife = 80;
        life = maxLife;
        attack = 3;
        useCost = 3;
        alive = false;
        getImage();
    }

    public void getImage(){
        up1 = setup("/Images/projectile/Arrow Up",gp.tileSize,gp.tileSize);
        up2 = setup("/Images/projectile/Arrow Up",gp.tileSize,gp.tileSize);
        down1 = setup("/Images/projectile/Arrow Down",gp.tileSize,gp.tileSize);
        down2 = setup("/Images/projectile/Arrow Down",gp.tileSize,gp.tileSize);
        left1 = setup("/Images/projectile/Arrow Left",gp.tileSize,gp.tileSize);
        left2 = setup("/Images/projectile/Arrow Left",gp.tileSize,gp.tileSize);
        right1 = setup("/Images/projectile/Arrow Right",gp.tileSize,gp.tileSize);
        right2 = setup("/Images/projectile/Arrow Right",gp.tileSize,gp.tileSize);
    }

    @Override
    public boolean haveStamina(Entity user){

        boolean haveStamina = false; 
        if(user.stamina >= useCost){
            haveStamina = true;
        }
        return haveStamina;
    }
    @Override
    public void substractStamina(Entity user){
        user.stamina -= useCost;
        if(user.stamina <= useCost){
            gp.ui.addMessage("Insufficient Stamina!");
        }
    }
}
