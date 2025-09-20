import java.io.File;

import java.time.LocalTime;
import java.util.Scanner;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class AlarmClock implements Runnable {
   LocalTime time;
    String fileName;
    Scanner scanner;

    public AlarmClock(LocalTime time ,String fileName , Scanner scanner) {
        this.time = time;
        this.fileName = fileName;
        this.scanner = scanner;

    }

    @Override
    public void run() {
        while (LocalTime.now().isBefore(time)) {
            try {
                System.out.println(LocalTime.now());
                Thread.sleep(1000); // Check every second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        playSound(fileName);
        

        scanner.close();
    }

    public void playSound(String fileName) {
        File soundFile = new File(fileName);

        try(AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile)) {
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
         System.out.println("Press Enter to stop the alarm...");
scanner.nextLine();
clip.stop();
                    // Do not close the scanner here
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        // Code to play sound from the specified file

    }
}