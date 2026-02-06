public class OneToN {

    public static void main(String[] args) {
      int ans=print(10);
        System.out.println(ans);
    }

     static int print(int n){

        for(int i=1;i<n;i++){
            System.out.println(i+ " ");
        }

         return n;
     }
}
