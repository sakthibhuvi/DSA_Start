public class SearchInRange {
    public static void main(String[] args) {

        int []arr={1,2,3,4,5};
        int target=4;
        int ans=FindByRange(arr,2,4,target);
        System.out.println(ans);
    }
    static int FindByRange(int []arr,int index1,int index2,int target){
        for (int i = index1; i <=index2 ; i++) {
            if (arr[i]==target){
                return i;
            }

        }
        return -1;
    }
}
