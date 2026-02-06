package If_Else;

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in) ;
        System.out.println("enter the amount of electricty used ");
        int quantity=in.nextInt();
        System.out.println("the rate is " + find(quantity));

    }
    static int find(int quantity){
        if(quantity>=0&&quantity<=100){
            return quantity*1;
        } else if (quantity>=101&&quantity<=200) {
            return quantity*2;
        }
        else{
            return quantity*3;
        }
    }

}
