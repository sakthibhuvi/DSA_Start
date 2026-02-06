import java.util.Scanner;

public class weight_convertor {
    public static void main(String[] args){
        System.out.println("WEIGHT CONVERSION PROGRAM");
        Scanner input=new Scanner(System.in);

        System.out.println("1: convert lbs to kgs");

        System.out.println("2:convert kgs to lbs");
        double kgs=0;
        double lbs=0;
        System.out.println("enter the option 1 or 2 ");
        int option= input.nextInt();
        if (option==1){
            System.out.println("enter the weight in lbs");
            lbs=input.nextDouble();
            lbs=lbs*0.45359237;

            System.out.printf(" the kgs weight is %.1f",lbs);
        } else if (option==2) {
            System.out.println("enter the weight in kgs");
             kgs=input.nextDouble();
            kgs=kgs*2.20462;
            System.out.printf(" the lbs  weight is %.1f",kgs);

        }else{
            System.out.println("invalid");
        }

    }
}
