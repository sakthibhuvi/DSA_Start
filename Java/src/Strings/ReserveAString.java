package Strings;

public class ReserveAString {
    public static void main(String[] args) {

        String name="Hello";
        String rev="";
int n=name.length();
        for (int i = n-1; i >=0 ; i--) {
            char ch=name.charAt(i);
            rev=rev+ch;
        }
        System.out.println(rev);
    }
}
