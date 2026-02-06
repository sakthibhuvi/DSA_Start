public class MaximumWealth {
    public static void main(String[] args) {

        int[][] Accounts = {
                {1, 2, 3},
                {4, 5, 6},
                {0,0,0}
        };
        System.out.println(find(Accounts));
    }
static int find(int[][]accounts){
    int ans=Integer.MIN_VALUE;
        for (int i=0;i< accounts.length;i++){
            int sum=0;
            for (int j=0;j<accounts[i].length;j++){
                sum=sum+accounts[i][j];
            }
            if (ans<sum){
                ans=sum;
            }
        }
        return ans;
}

}
