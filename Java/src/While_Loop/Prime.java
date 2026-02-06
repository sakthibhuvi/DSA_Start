package While_Loop;

public class Prime {
    public static void main(String[] args) {
        int num=9;
        int i=2;

        boolean isprime=true;

        while(i<num){
            if(num%i==0){
                isprime=false;
               break;
            }
            i++;
        }
        System.out.println(isprime?"prime":"not prime");
    }
}
