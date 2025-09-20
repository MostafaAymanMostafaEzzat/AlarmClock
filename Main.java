import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


class Main {
    public static void main(String[] args) {
        String AlarmTime;
        String fileName = "the-last-point-beat-electronic-digital-394291.wav"; // Specify your alarm sound file here
        System.out.println("Hello, World!");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter alarm time in HH:mm:ss format:");
        AlarmTime = scanner.nextLine();
        LocalTime time = LocalTime.parse(AlarmTime , DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println(time);

        AlarmClock alarmClock = new AlarmClock(time , fileName ,scanner);
        Thread alarmThread = new Thread(alarmClock);
        alarmThread.start();
        
    }

}