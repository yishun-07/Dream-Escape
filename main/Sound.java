package main;

import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

public class Sound {
    Clip clip;
    URL soundURL[] = new URL[30];
    FloatControl fc;
    int volumeScale = 3;
    float volume;

    public Sound(){
        soundURL[0] = getClass().getResource("/Sound/BGM.wav");
        soundURL[1] = getClass().getResource("/Sound/PickUp.wav");
        soundURL[2] = getClass().getResource("/Sound/Open.wav");
        soundURL[3] = getClass().getResource("/Sound/PickUpKey.wav");
        soundURL[4] = getClass().getResource("/Sound/Attack.wav");
        soundURL[5] = getClass().getResource("/Sound/Injured.wav");
        soundURL[6] = getClass().getResource("/Sound/swordSwing.wav");
        soundURL[7] = getClass().getResource("/Sound/shotArrow.wav");
        soundURL[8] = getClass().getResource("/Sound/fastArrow.wav");
    }

    public void setFile(int i){
        
        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            clip = AudioSystem.getClip();
            clip.open(ais);
            fc = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
            checkVolume();
        } catch (Exception e) {
        }
    }
    public void play(){
        clip.start();
    }
    public void loop(){
        clip.loop(clip.LOOP_CONTINUOUSLY);
    }
    public void stop(){
        clip.stop();
    }
    public void checkVolume(){

        switch(volumeScale){
            case 0 ->{volume = -80f;}
            case 1 ->{volume = -20f;}
            case 2 ->{volume = -12f;}
            case 3 ->{volume = -5f;}
            case 4 ->{volume = 1f;}
            case 5 ->{volume = 6f;}
        }
        fc.setValue(volume);
    }
}
