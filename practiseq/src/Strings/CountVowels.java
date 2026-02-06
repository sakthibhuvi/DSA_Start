package Strings;

public class CountVowels {
    public static void main(String[] args) {

        String name="sakthi";
        int voewls=0;
        int constant=0;
        for (int i = 0; i < name.length(); i++) {
            char ch=name.charAt(i);
            if(ch=='a' ||ch=='e'||ch=='i' ||ch=='o'||ch=='u'){
                voewls++;

            }
            else{
                constant++;
            }
        }
        System.out.println("the voweles in this string is  " + voewls);
    }
}
