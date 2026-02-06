public class FinDMaxIn2d {
    public static void main(String[] args) {
        int [][]arr={
                {123,2,3},
                {4,545,644},
                {7234,8,9}
        };

        int max=arr[0][0];
        int ans=res(arr,max);
        System.out.println(ans);

    }
    static int  res(int [][]arr,int max){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length;j++) {
                if (max<arr[i][j]){
                    max=arr[i][j];
                }


            }

        }
        return max;
    }

}
