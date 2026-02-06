import java.util.Scanner;

public class Compound_interest {


    public static void main(String[] args){
        Scanner input=new Scanner(System.in);

        System.out.println("enter the prinicipl amlount");
        double prinicipal=input.nextDouble();

        System.out.println("enter the interst");
        double interest=input.nextDouble()/100;

        System.out.println("enter the compounded");
        int compoundedyear=input.nextInt();

        System.out.println("enter the no  of year");
        int year=input.nextInt();
        double amount;





        amount=prinicipal*Math.pow(1+interest/compoundedyear,compoundedyear*year);

        System.out.println("the amount after " + year + " is " + amount);
    }


}
