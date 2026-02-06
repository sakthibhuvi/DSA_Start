import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class main {

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        LocalTime alarmTime= null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String filepath="src\\Aaluma-Doluma.wav";


        while (alarmTime == null) {
            try {
                System.out.println("enter the alarm time (HH:mm:ss)");
                String inputime = scanner.nextLine();

                alarmTime = LocalTime.parse(inputime,formatter);
                System.out.println("alarm setted for" + alarmTime);

            } catch (DateTimeParseException e) {
                System.out.println("wrong");
            }
        }
Alarmclock alarmclock=new Alarmclock(alarmTime,filepath,scanner);
        Thread alarmthread=new Thread(alarmclock);
        alarmthread.start();


    }}













