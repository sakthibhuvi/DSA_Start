package Arrays;

import java.util.Arrays;

public class ReserveArray {

    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        int n=arr.length-1;
        int []rev=new int[n];
int j=0;
        for (int i = n-1; i >=0 ; i--) {
         rev[j]  =arr[i];
         j++;

        }
        System.out.print(Arrays.toString(rev));
        }
    }

