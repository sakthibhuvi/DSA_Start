public class FindByNum {
    public static void main(String[] args) {

        int []num={1,2,3,4,5,};
        int target=7;
        int ans=findnum(num,target);
        System.out.println(ans);

    }

    static  int findnum(int []arr,int target){
        if(arr.length==0){
            return -1;
        }

        for(int i=0;i <arr.length;i++){
            if(arr[i]==target){
                return  +i;
            }
        }
        return -1;
    }
}
