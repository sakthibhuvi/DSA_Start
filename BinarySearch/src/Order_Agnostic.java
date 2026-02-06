public class Order_Agnostic {
    public static void main(String[] args) {
int []arr={1,3,5,7,9};
int target=8;

int ans=find(arr,target);
        System.out.println(ans);
    }
    static int find(int [] arr,int target ) {

        int start = 0;
        int end = arr.length - 1;
        boolean asec;
        if (arr[start] < arr[end]) {
            asec = true;
        } else {
            asec = false;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (asec) {
                if (target < arr[mid]) {
                    end=mid-1;
                } else {
                    start=mid+1;
                }
            } else {
                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }

            }
        }
        return -1;
    }

    }




