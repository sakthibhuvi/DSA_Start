import java.util.Scanner;

public class sakthbhu {

    public static void main(String[] args) {
        Scanner INPUT = new Scanner(System.in);

       String response=" ";
       while(!response.equals("Q")){

           System.out.println("you are playing");
           System.out.println("press q to quit");
           response=INPUT.nextLine();
       }
        System.out.println("you quitted");
}}