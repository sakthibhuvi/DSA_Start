package If_Else;

import java.util.Scanner;

public class CharacterClassification {
    public static void main(String[] args) {

        Scanner in=new Scanner(System.in);

        System.out.println("enter the character");
        char ch=in.next().charAt(0);

        System.out.println(find(ch));

    }

    static String find(char ch){
        if (ch=='a'||ch=='e'|| ch=='i'|| ch=='o'||ch=='u'){
            return "it is vowel";
        } else if (ch=='A'||ch=='E'|| ch=='I'|| ch=='O'||ch=='U') {
            return "it is vowel";
        }
        else if(ch>='0'&&ch<='9'){
            return "it is digit";
        } else if (ch>='A' && ch<='Z' ||ch>='a' && ch<='z' ) {
            return "it is consents";

        }
        else {
            return "symbol";
        }
    }
}
