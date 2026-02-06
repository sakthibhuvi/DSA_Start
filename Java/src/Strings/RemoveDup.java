package Strings;

public class RemoveDup {

    public static void main(String[] args) {
        String word = "programming";
        String dup = "";
        for (int i = 0; i <word.length() ; i++) {
            char ch=word.charAt(i);
            if(dup.indexOf(ch)==-1){
                dup=dup+ch;
            }

        }
        System.out.println(dup);
    }
}
