package newpack;

public class FindInMountainArray {

    public static void main(String[] args) {
        int []arr={1,2,3,4,5,5,6};
        int target=5;
        System.out.println(search(arr,target));
    }
    static int search(int []arr,int target){
        int find=peak(arr);
        int first=binary(arr,target,0,find);
        if(first!=-1){
            return first;
        }
        else{
            return binary(arr,target,find+1,arr.length-1);
        }
    }
    static int peak(int []arr){

        int start=0;
        int end=arr.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(arr[mid]<arr[mid+1]){
                start=mid+1;
            }else{
                end=mid;
            }
        }
        return start;
    }
    static int binary(int []arr,int target,int start,int end){
        boolean asec;
        if(arr[start]<arr[end]){
            asec=true;
        }else{
            asec=false;
        }
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(asec){
                if(arr[mid]<target){
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }else{
                if (arr[mid]<target){
                    start=mid+1;
                }else{
                    end=mid+1;
                }
            }
        }
        return -1;
    }
}
