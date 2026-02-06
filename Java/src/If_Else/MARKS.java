package If_Else;

import java.util.Scanner;

public class MARKS {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int marks=in.nextInt();
        System.out.println(grade(marks));

    }
    static String grade(int marks){
        if(marks<0||marks>100){
            return "invalid marks";

        }
       else if(marks<50){
            return "fail";
        } else if (marks>=50&&marks<=74) {
            return "grade c";

        }
        else if (marks>=75&&marks<=89) {
            return "grade b";

        }
        else {
            return "grade a";
        }
    }
}
