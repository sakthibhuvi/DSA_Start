package Strings;

public class removedup {
    public static void main(String[] args) {
        String word="program";
        String result="";
        for (int i = 0; i < word.length(); i++) {
            char ch=word.charAt(i);
            if(result.indexOf(ch)==-1){
                result=result+ch;
            }

        }
        System.out.println(result);
    }
}
