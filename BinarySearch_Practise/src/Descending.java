public class Descending {
    public static void main(String[] args) {
        int []arr={7,6,5,4,3,2,1};
        int target=1;
        System.out.print(find(arr,target));
    }
    static int find(int []arr, int target){
        int start=0;
        int end=arr.length-1;


        while(start<=end){
            int mid=start+(end-start)/2;
            if(target==arr[mid]){
                return mid;
            }
            if(target>arr[mid]){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return -1;
    }
}
