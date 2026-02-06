import java.util.Arrays;

public class SearchString {
    public static void main(String[] args) {

        String name="bhuvi";
        char target='i';
boolean ans=res(name,target);
        System.out.println(ans);
        System.out.println(Arrays.toString(name.toCharArray()));
    }
    static  boolean res(String name,char target){
        if(name.length()==0){
            return false;
        }
        for (int i = 0; i < name.length(); i++) {
            if(name.charAt(i)==target){
                return true;
            }
        }
        return false;
    }
}
