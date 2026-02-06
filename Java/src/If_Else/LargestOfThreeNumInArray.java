package If_Else;

import java.util.Scanner;

public class LargestOfThreeNumInArray {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
int [] arr=new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("enter the number " + i);
            arr[i]=in.nextInt();
        }
        int max=arr[0];
        for(int j=0;j< arr.length;j++){

            if(max<arr[j]){
                max=arr[j];
            }

        }
        System.out.println(" the largest number is " + max);
        }

    }

