import java.util.Scanner;

public class Temperature_convertor {

    public static void main(String[] args){

        Scanner input=new Scanner(System.in);
        double temperaturee;
        double newtemperature;

        String unit;

        System.out.println("enter the temperature");
        temperaturee=input.nextDouble();

        System.out.println("convert to celsius or fahrenheit (C/F)");
        unit= input.next().toUpperCase();
        newtemperature=(unit.equals("c")) ?(temperaturee-32) *5/9:(temperaturee*5/9)+32;

        System.out.printf("%.1f",newtemperature);
    }
}
