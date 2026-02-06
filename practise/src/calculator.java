import java.util.Scanner;

public class calculator {


    public static void main(String[] args){


        Scanner input=new Scanner(System.in);

        double num1;
        double num2;
        char operator;
        double result=0;
        boolean valid;

        System.out.println("enter the num1 ");
        num1=input.nextDouble();

        System.out.println("enter the opertor (+,-,*,/,%)");
        operator=input.next().charAt(0);

        System.out.println("enter the num2 ");
        num2=input.nextDouble();

        switch (operator){
            case '+' ->result=num1+num2;
            case '-' ->result=num1-num2;
            case '*' ->result=num1*num2;
            case '/' ->{
                if (num2==0){
                    System.out.println("cannot divide by zeroo");
                    valid=false;
                }
            }
            case '%'->result=num1%num2;
            default -> {
                System.out.println("enter the correct value");
                valid=false;
            }


        }
        if (valid=true){
            System.out.println(result);
        }
    }

}
