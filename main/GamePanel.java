package main;

import entity.Entity;
import entity.Player;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.*;
import tile.TileManager;

public class GamePanel extends JPanel implements Runnable {

    // Screen settings
    final int originalTileSize = 16;
    final int scale = 4;
    public final int tileSize = originalTileSize * scale;
    public final int maxScreenCol = 20;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol;
    public final int screenHeight = tileSize * maxScreenRow;

    // World settings
    public final int maxWorldCol = 80;
    public final int maxWorldRow = 80;

    // Full screen
    int screenWidth2 = screenWidth;
    int screenHeight2 = screenHeight;
    public boolean fullScreenOn = false;

    // FPS
    int FPS = 60;

    // Game objects
    public Player player;
    public Entity[] obj = new Entity[20];
    public Entity[] npc = new Entity[10];
    public Entity[] monster = new Entity[20];
    public ArrayList<Entity> projectileList = new ArrayList<>();
    ArrayList<Entity> entityList = new ArrayList<>();

    // Other systems
    public TileManager tileM;
    public KeyHandler keyH;
    public CollisionChecker cChecker;
    public AssestSetter eSetter;
    public UI ui;
    public EventHandler eHandler;
    public Config config;
    public Sound music = new Sound();
    public Sound se = new Sound();

    // Game states
    public int gameState; 
    public final int titleState = 0; 
    public final int playState = 1; 
    public final int pauseState = 2; 
    public final int dialogueState = 3;
    public final int characterState = 4; 
    public final int optionState = 5; 
    public final int gameOverState = 6;

    private Thread gameThread;
    private BufferedImage tempScreen;
    private Graphics2D g2;

    public GamePanel() {
        System.out.println("GamePanel constructor started");

        // Basic JPanel setup
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        // Key handler
        keyH = new KeyHandler(this);
        this.addKeyListener(keyH);

        // Initialize player and systems
        System.out.println("Before UI init");
        ui = new UI(this);
        System.out.println("After UI init, before Player init");
        player = new Player(this, keyH);
        System.out.println("After Player init, before TileManager init");
        tileM = new TileManager(this);
        System.out.println("After TileManager init");

        cChecker = new CollisionChecker(this);
        System.out.println("After CollisionChecker init");
        eSetter = new AssestSetter(this);
        System.out.println("After AssestSetter init");
        eHandler = new EventHandler(this);
        System.out.println("After EventHandler init");
        config = new Config(this);
        System.out.println("After Config init");

        // Prepare double buffering
        tempScreen = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
        g2 = (Graphics2D) tempScreen.getGraphics();

        // Initial game state
        gameState = titleState;

        System.out.println("GamePanel constructor finished"); // Allah
    }

    public void setupGame(){ 
        eSetter.setObject(); 
        eSetter.setNPC(); 
        eSetter.setMonster();
        gameState = titleState; 
        tempScreen = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB); 
        g2 = (Graphics2D)tempScreen.getGraphics(); 
        if(fullScreenOn == true){ 
            setFullScreen(); 
        } 

        startGameThread();
     } 

     public void setFullScreen(){
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        gd.setFullScreenWindow(Main.window);

        //Set Full Screen
        screenWidth2 = Main.window.getWidth();
        screenHeight2 = Main.window.getHeight();


     }

    public void retry(){ 
        player.setDefaultPosition(); 
        player.restoreLifeAndStamina(); 
        eSetter.setNPC(); 
        eSetter.setMonster(); 
    } 
    public void restart(){ 
        player.setDefaultValues();
        player.setItems(); 
        eSetter.setObject(); 
        eSetter.setNPC(); 
        eSetter.setMonster(); 
    }

    // Call this **after adding GamePanel to JFrame** in Main
    public void startGameThread() {
        if (gameThread == null) {
            gameThread = new Thread(this);
            gameThread.start();
        }
    }

    @Override
    public void run() {
        double drawInterval = 1000000000.0 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while (gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                drawToTempScreen();
                drawToScreen();
                delta--;
                drawCount++;
            }

            if (timer >= 1000000000) {
                drawCount = 0;
                timer = 0;
            }
        }
    }

    public void update(){ 
        if(gameState == playState){ 
            player.update(); 
            for (Entity npc1 : npc) { 
                if (npc1 != null) { 
                    npc1.update(); 
                } 
            } 
            for (int i = 0; i < monster.length; i++){ 
                if(monster[i] != null){ 
                    if(monster[i].alive == true && monster[i].dying == false){ 
                        monster[i].update(); 
                    } 
                    if(monster[i].alive == false){ 
                        monster[i].checkDrop(); monster[i] = null; 
                    } 
                } 
            } for (int i = 0; i < projectileList.size(); i++){ 
                if(projectileList.get(i) != null){ 
                    if(projectileList.get(i).alive == true){ 
                        projectileList.get(i).update();
                    } 
                    if(projectileList.get(i).alive == false){ 
                        projectileList.remove(i); 
                    } 
                } 
            } 
        } if(gameState == pauseState){ } 
        if(gameState == dialogueState){ }   

    }

    public void drawToTempScreen(){ 
        long drawStart = 0; 
        if(keyH.showDebugText == true){ 
            drawStart = System.nanoTime(); 
        } if(gameState == titleState){ 
            ui.draw(g2); 
        }else{ 
            tileM.draw(g2); //Add entities to the Array List 
            entityList.add(player); 
            for (Entity npc1 : npc) { 
                if (npc1 != null) { 
                    entityList.add(npc1); 
                } 
            } for (Entity obj1 : obj){ 
                if(obj1 != null){ 
                    entityList.add(obj1); 
                } 
            } 
            for (Entity mons1 : monster){ 
                if(mons1 != null){ 
                    entityList.add(mons1); 
                } 
            } for (Entity proj1 : projectileList){ 
                if(proj1 != null){ 
                    entityList.add(proj1); 
                } 
            } 
            //Sort 
            Collections.sort(entityList, (Entity e1, Entity e2) -> { 
                int result = Integer.compare(e1.worldY,e2.worldY); return result; }); 
                //Draw Entities 
            for (int i = 0; i < entityList.size();i++) { 
                entityList.get(i).draw(g2);
            } 
            //Empty Entity List 
            entityList.clear(); 
            ui.draw(g2); 
        } 
        if(keyH.showDebugText == true){ 
            long drawEnd = System.nanoTime(); 
            long passed = drawEnd - drawStart; 
            g2.setFont(new Font("Arial",Font.PLAIN,20)); 
            g2.setColor(Color.white); 
            int x = 10; 
            int y = 400; 
            int lineHeight = 20; 
            g2.drawString("WorldX" + player.worldX, x,y); 
            y+=lineHeight; g2.drawString("WorldY" + player.worldY, x,y); 
            y+=lineHeight; g2.drawString("Col" + (player.worldX + player.solidArea.x)/tileSize, x,y); 
            y+=lineHeight; g2.drawString("Row" + (player.worldY + player.solidArea.y)/tileSize, x,y); 
            y+=lineHeight; g2.drawString("Draw Time: "+passed, x, y); 
        } 
    }

    public void drawToScreen() {
        Graphics g = getGraphics();
        g.drawImage(tempScreen, 0, 0, screenWidth2, screenHeight2, null);
        g.dispose();
    }

    // Optional: play music / sound
    public void playMusic(int i) { music.setFile(i); music.play(); music.loop(); }
    public void stopMusic() { music.stop(); }
    public void soundEffect(int i) { se.setFile(i); se.play(); }
}
