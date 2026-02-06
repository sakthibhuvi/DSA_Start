package Arrays;

public class TwoSums {
    public static void main(String[] args) {
        int []arr={1,2,6,7};
        int target=9;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length ; j++) {
                if(arr[i]+arr[j]==target){
                    System.out.println("the element is " + arr[i] + " " + arr[j]);
                }

            }

        }
    }
}
