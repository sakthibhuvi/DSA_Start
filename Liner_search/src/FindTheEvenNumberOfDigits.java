public class FindTheEvenNumberOfDigits {

    public static void main(String[] args) {
        int []arr={1,3,2,6,790};

int ans=find(arr);
        System.out.println(ans);
        }
        static int find(int []arr) {

int count=0;
            for (int num : arr) {
                if (even(num)) {
                    count++;
                }
            }
            return  count;
        }

     static boolean even(int num) {
int numofdigit=digit(num);
if (numofdigit%2==0){
    return true;
}
return false;

    }
    static int digit(int num){
        int count=0;
        while(num>0){
            count++;
            num=num/10;

        }

return count;
    }
}
