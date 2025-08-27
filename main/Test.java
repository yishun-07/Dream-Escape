package main;

import java.awt.Color;
import javax.swing.JFrame;

public class Test {
    public static void main(String[] args) {
        System.out.println("Test started");
        
        JFrame testFrame = new JFrame("Test Window");
        testFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        testFrame.setSize(800, 600);
        
        GamePanel testPanel = new GamePanel();
        testPanel.setBackground(Color.RED);
        testFrame.add(testPanel);
        
        testFrame.setLocationRelativeTo(null);
        testFrame.setVisible(true);
        
        System.out.println("Test window created");
        
        // Keep the program running
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Test completed");
    }
}