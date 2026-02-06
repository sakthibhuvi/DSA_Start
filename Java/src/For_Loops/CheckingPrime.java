package For_Loops;

public class CheckingPrime {
    public static void main(String[] args) {
        int num=9;
        boolean isprime=true;
        if (num<=1){
            isprime=false;

        }
        for (int i = 2; i < num; i++) {
            if (num%i==0){
                isprime=false;
            }
        }
        if (isprime){
            System.out.println("it is prime");
        }else{
            System.out.println("it is not prime");
        }


    }
}
