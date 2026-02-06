package Strings;

public class LargestWord {
    public static void main(String[] args) {


        String Sen = "java is most lovable ";

        String[] words = Sen.split(" ");
        String largest = "";
        for (String word:words){
            if (word.length()>largest.length()){
                largest=word;
            }
        }
        System.out.println(largest);

    }
}
