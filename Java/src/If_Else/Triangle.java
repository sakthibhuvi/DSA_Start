package If_Else;

import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);

        System.out.println("enter the side A");
        int A=in.nextInt();

        System.out.println("enter the side B");
        int B=in.nextInt();

        System.out.println("enter the side C");
        int C=in.nextInt();

        System.out.println(find(A,B,C));

    }
    static String find(int a ,int b,int c){

        if(a+b>c || b+c>a || c+a>b){
            return "valid";
        }
        else {
            return "invalid";
        }

    }
}
