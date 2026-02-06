public class S
{
    public static void main(String[] args) {

        String Og="HELLO";
        String rev="";
        for (int i=Og.length()-1;i>=0;i--){
            rev=rev+Og.charAt(i);
        }
        if(Og.equals(rev)){
            System.out.println("yes it is a palindrome");
        }
        else {
            System.out.println("no");
        }

    }
}
