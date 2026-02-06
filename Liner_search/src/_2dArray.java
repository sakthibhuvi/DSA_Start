import java.util.Scanner;

public class _2dArray {
    public static void main(String[] args) {
        int [][] arr=new int[3][3];
        Scanner in=new Scanner(System.in);

        for (int i = 0; i < arr.length ; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println("enter the element of row " +i+ " and column of " + j);
                 arr[i][j]=in.nextInt();
            }
        }

        for (int i = 0; i < arr.length ; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]);

            }
            System.out.println();
        }

    }
}
