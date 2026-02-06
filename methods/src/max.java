public class max {
    public static void main(String[] args) {

        int[] arr = {1, 2,100 ,3, 4,99};
       // System.out.println( Max(arr, 3, 5));
        rev(arr);
    }

    static void rev(int arr[]) {
        int start = 0;
        int end = arr.length - 1;
        while(start<end){
            swap(arr,start,end);
            start++;
            end--;

        }
    }
    static void swap(int []arr,int index1,int index2){
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
    }

    static int Max(int arr[],int start,int end) {
        int max = arr[0];
        for (int i=start;i<=end;i++) {
            if (max <arr[i]) {
                max = arr[i];
            }



        }
        return max;
    }}



