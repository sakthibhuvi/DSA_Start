package Strings;

public class FirstNonRepeating {
    public static void main(String[] args) {

        String word="abbacdd";
        for (int i = 0; i <word.length() ; i++) {
            char ch=word.charAt(i);

            if (word.indexOf(ch)==word.lastIndexOf(ch)){
                System.out.println(ch);
                break;
            }
        }
    }
}
