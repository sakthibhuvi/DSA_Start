package Arrays;

public class CheckSorted {
    public static void main(String[] args) {

        int []arr={10,9,1,2,4};
        boolean sorted=true;
        for (int i = 0; i <arr.length-1 ; i++) {
            if(arr[i]>arr[i+1]){
                sorted=false;
            }
        }
        if(sorted){
            System.out.println("array is sorted");
        }
        else{
            System.out.println("array is not sorted");
        }
    }

}
