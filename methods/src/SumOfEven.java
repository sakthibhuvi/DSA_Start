public class SumOfEven {
    public static void main(String[] args) {

       Sum(10);
    }

    static void Sum(int num){
        int sum=0;
        for(int i=0;i<=num;i++){

            if(i%2==0){
                sum=sum+i;

            }
        }
        System.out.println(sum);
    }
}
