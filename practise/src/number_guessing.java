import java.util.Random;
import java.util.Scanner;

public class number_guessing {

    public static void main(String[] args){

        Scanner input=new Scanner(System.in);
        Random num=new Random();

        int min=1;
        int max=10;
        int random=num.nextInt(min,max+1);
        int guess=0;
        int attempts=0;


        while(guess!=random){
            System.out.println("enter the guessing number");
            guess=input.nextInt();
            attempts++;

        }
        System.out.println("finally u guessed a number " + guess);
        System.out.println("your  took in  "  + attempts );
    }
}
