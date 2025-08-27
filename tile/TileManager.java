package tile;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;
import main.GamePanel;
import main.UtilityTool;

public class TileManager {
    GamePanel gp;
    public Tile[] tile;
    public int mapTileNum[][];
    
    public TileManager (GamePanel gp){
        this.gp = gp;
        
        tile = new Tile[20];
        mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];
        
        getTileImage();
        loadMap("/Images/map/world1.txt");
    }

    public void getTileImage(){

            setup(0, "Water" , true);
            setup(1, "Big Rock Water" , true);
            setup(2, "Paddles Water" , true);
            setup(3, "Grass" , false);
            setup(4, "Tree" , true);
            setup(5, "Grass Edge Left" , false);
            setup(6, "Grass Edge Right" , false);
            setup(7, "Grass Edge Top" , false);
            setup(8, "Grass Edge Bottom" , false);
            setup(9, "Path" , false);
            
    }

    public void setup(int index, String imagePath, boolean collision){
        UtilityTool uTool = new UtilityTool();
        try{
            tile[index] = new Tile();
            tile[index].image = ImageIO.read(getClass().getResource("/Images/Tile/" + imagePath + ".png"));
            tile[index].image = uTool.scaledImage(tile[index].image, gp.tileSize, gp.tileSize);
            tile[index].collision = collision;
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    public void loadMap(String filePath){
        try {
            InputStream is = getClass().getResourceAsStream(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            for (int row = 0; row < gp.maxWorldRow; row++) {
                String line = br.readLine();
                String[] numbers = line.split(" ");
                for (int col = 0; col < gp.maxWorldCol; col++) {
                    int num = Integer.parseInt(numbers[col]);
                    mapTileNum[col][row] = num;
                }
            }br.close();
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }
    public void draw(Graphics2D g2){
    // ← disable smoothing for all subsequent drawImage() calls
        g2.setRenderingHint(
            RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR
        );

        for (int row = 0; row < gp.maxWorldRow; row++) {
            for (int col = 0; col < gp.maxWorldCol; col++) {

                int tileNum = mapTileNum[col][row];
                int worldX  = col * gp.tileSize;
                int worldY  = row * gp.tileSize;
                int screenX = worldX - gp.player.worldX + gp.player.screenX;
                int screenY = worldY - gp.player.worldY + gp.player.screenY;

                if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
                    worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
                    worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
                    worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {
                    // draw without any further scaling (tile.image is already 32×32)
                    g2.drawImage(tile[tileNum].image, screenX, screenY, null);
                }
            }
        }
    }
}

