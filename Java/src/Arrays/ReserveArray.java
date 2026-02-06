package Arrays;

import java.util.Arrays;

public class ReserveArray {
    public static void main(String[] args) {
        int []arr={1,2,3,4};
        int n= arr.length;
        int []rev=new int[n];
        int j=0;
        for (int i = n-1; i >=0 ; i--) {
            rev[j]=arr[i];
            j++;
        }
        System.out.println(Arrays.toString(rev));
    }
}
