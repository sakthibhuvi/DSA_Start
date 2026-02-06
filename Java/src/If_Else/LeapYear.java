package If_Else;

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("enter the year ,i can find leap year or not ");
int year= in.nextInt();

        System.out.println(find(year));
    }
    static String find(int year){
        if(year%400==0){
            return "it is a leap year " + year;
        } else if (year%100==0) {
            return "it is a not  leap year " + year;
        }else if (year%4==0) {
            return "it is a  leap year " + year;
        }
        return "it is not a leap year";
    }
}
