package If_Else;

import java.util.Scanner;

public class SalaryBonusCalculation {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);

        System.out.println("enter the salary");
        int salary=in.nextInt();

        System.out.println("enter the experience");
        int experience=in.nextInt();

        System.out.println( find(salary,experience) + " % bonus");

    }
    static int find(int salary,int experience){
        if(experience>=5&&salary<50000){
            return 10;
        } else if (experience>=5&&salary>=50000) {
            return 7;

        }
        else{
            return 0;
        }
    }
}
