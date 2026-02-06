package If_Else;

public class LargestNum {
    public static void main(String[] args) {

        int a=2;
        int b=5;
        int c=1;
        if(a>=b&&a>=c){
            System.out.println("the largest num is " + a);
        }
        else if (b>=a&&b>=c){
            System.out.println("the largest num is " + b);
        }
        else{
            System.out.println("the largest num is " + c);
        }
        }
    }

