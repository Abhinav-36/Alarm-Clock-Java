import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;
        String filePath = "So-Baby-Pull-Me-Closer.wav";

        while (alarmTime == null) {
            try{
                System.out.print("Please enter Alarm time(HH:MM:SS): ");
                String res = input.nextLine();
                alarmTime = LocalTime.parse(res, formatter);
                System.out.println("Alarm time: " + alarmTime);
            }catch (DateTimeParseException e){
                System.out.println("Invalid Alarm Time");
            }
        }

        Thread alarmClockThread = new Thread(new AlarmClock(alarmTime,filePath,input));
        alarmClockThread.start();



    }
}