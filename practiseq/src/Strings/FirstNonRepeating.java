package Strings;

public class FirstNonRepeating {
    public static void main(String[] args) {

        String word="aabbcdd";
        for (int i = 0; i < word.length(); i++) {
            if(word.indexOf(word.charAt(i))==word.lastIndexOf(word.charAt(i))){
                System.out.println(word.charAt(i));
                break;
            }

        }
    }
}
