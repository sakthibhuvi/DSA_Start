package Arrays;

import java.util.Arrays;

public class Movezero {
    public static void main(String[] args) {
        int []arr={0,1,0,2,0};
        int n=arr.length;
        int []result=new int[n];
        int index=0;

        for (int i = 0; i < n; i++) {

            if(arr[i]!=0){
                result[index]=arr[i];
                index++;
            }
        }
        System.out.println(Arrays.toString(result));
    }
}
