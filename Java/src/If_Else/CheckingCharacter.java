package If_Else;

import java.util.Scanner;

public class CheckingCharacter {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("enter the Character");
       char ch=in.next().charAt(0);

        System.out.println(find(ch));

    }
    static String find(char ch){
    if (ch>='A'&& ch<='Z'){
        return "is capital ";
    } else if (ch>='0'&& ch<='9') {
        return "is number ";
    }
    else if (ch>='a'&& ch<='z') {
        return "is small ";
    }
    else {
        return "is symbol";
    }

    }
}
