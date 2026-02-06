public class FindTheMinAtRange {
    public static void main(String[] args) {
     int []arr={1,2,3,4,5};
     int min=Integer.MIN_VALUE;

     int ans=res(arr,min,3,4);
        System.out.println(ans);
    }
    static int res(int []arr,int min,int start,int end){
        for (int i = start; i <=end; i++) {
            if (min<arr[i]){
                min=arr[i];
                return min;
            }

        }
        return -1;
    }

}
