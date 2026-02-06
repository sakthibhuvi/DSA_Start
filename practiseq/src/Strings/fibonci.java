package Strings;

public class fibonci {
    public static void main(String[] args) {

        int a=0;
        int b=1;
        for (int i = 1; i <=5; i++) {

            System.out.println(b) ;
            int c=a+b;
            a=b;
            b=c;
        }
    }
}
