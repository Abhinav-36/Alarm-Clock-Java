import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;

public class AlarmClock implements Runnable {

    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner input;

    AlarmClock(LocalTime alarmTime, String filePath, Scanner input) {
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.input = input;
    }

    @Override
    public void run() {
        while (LocalTime.now().isBefore(alarmTime)) {
            try {
                System.out.printf("\r%02d:%02d:%02d", LocalTime.now().getHour(),
                        LocalTime.now().getMinute(),
                        LocalTime.now().getSecond());
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread Interrupted");
            } catch (IllegalArgumentException e) {
                System.out.println("Time cannot be negative");
            }
        }
        playAudio(filePath);
    }

    public void playAudio(String filePath) {

        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(filePath));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
            System.out.print("\nPress *Enter* to stop the alarm");
            input.nextLine();
            clip.stop();

            input.close();
        }catch (LineUnavailableException e){
            System.out.println("Audio line not available");
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
        catch (UnsupportedAudioFileException e) {
            System.out.println("Unsupported Audio File");
        }catch (IOException e){
            System.out.println("Something went wrong");
        }
    }

}

