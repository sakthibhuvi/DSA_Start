public class CeilingNum {
    public static void main(String[] args) {
        int []arr={1,3,5,7,9,11,13,15};
        int target=10;
        System.out.println(find(arr,target));
    }static int find(int []arr,int target){
        int start=0;
        int end=arr.length-1;
        boolean asec;
        if (arr[start]<arr[end]){
            asec=true;
        }else {
            asec=false;
        }
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            if (asec){
                if(target>arr[mid]){
                  start=mid+1;
                }else{
                    end=mid-1;
                }
            }else {
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
            }
        return arr[start];
    }
}
