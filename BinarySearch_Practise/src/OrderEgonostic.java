public class OrderEgonostic {

    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6};
        int target=1;
        System.out.println(find(arr,target));
    }
    static int find(int []arr,int target){
        int start=0;
        int end=arr.length-1;
        boolean asec;
        if(arr[start]<arr[end]){
            asec=true;
        }else{
            asec=false;
        }
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target==arr[mid]){
                return mid;
            }
            if(asec){
                if(target<arr[mid]){
                    end=mid-1;


                }else{
                    start=mid+1;
                }
            }else{
                if(target<arr[mid]){
                    start=mid+1;
                }else{
                    end=mid-1;
                }

            }
        }
        return -1;
    }
}
