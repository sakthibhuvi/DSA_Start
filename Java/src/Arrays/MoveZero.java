package Arrays;

public class MoveZero {
    public static void main(String[] args) {
        int []arr={0,1,0,23};
        int n=arr.length;
        int []res=new int[n];
        int index=0;
      for(int i=0;i<n;i++){
          if(arr[i]!=0){
              res[index]=arr[i];

          }
        }
    }
}
