package Arrays;

public class SecondLargest {
    public static void main(String[] args) {
        int []arr={2,98,100};
        int max=arr[0];
        int second=Integer.MAX_VALUE;

        for( int num:arr){
            if(num>max){
                second=max;
                max=num;
            } else if (max>num&&second<num) {
                second=num;

            }
        }
        System.out.println(second);
    }
}
