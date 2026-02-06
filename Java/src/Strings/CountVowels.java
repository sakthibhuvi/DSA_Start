package Strings;

public class CountVowels {
    public static void main(String[] args) {

        String name="Sakthivelbhuvi";
        int vowels=0;
        int consents=0;
        for (int i=0;i<name.length();i++){
            char ch=name.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch=='A'|| ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
                vowels++;
            }else{
                consents++;
            }
        }
        System.out.println("voewls are "+ vowels);
    }
}
