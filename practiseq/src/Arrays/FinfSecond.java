package Arrays;

public class FinfSecond {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        int max=arr[0];
        int second=-1;
        for (int i = 0; i < arr.length; i++) {
            if(max<arr[i]){
                second=max;
                max=arr[i];
            } else if (arr[i]<max && arr[i]>second) {
                second=arr[i];

            }

        }
        System.out.println(" the second laegest element is " + second);
    }
}
