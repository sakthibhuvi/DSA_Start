import java.util.Random;

public class random {
    public static void main(String[] args){

        Random in=new Random();
       boolean ishead;
       ishead= in.nextBoolean();

       if (ishead){
           System.out.println("heads");
       }
       else {
           System.out.println("tails");
       }
    }


}
