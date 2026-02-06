import java.util.Scanner;

public class Shoppingcart {


    public static void main(String[] args){

        Scanner input=new Scanner(System.in);

        String food;
        double price;
        byte quantity;

        System.out.println("what item would you like to buy ");
        food=input.nextLine();

        System.out.println("what is the price for each");
        price=input.nextDouble();

        System.out.println("how many would you like ");
        quantity=input.nextByte();

        double total= price * quantity;

        System.out.println(" you have bought " + quantity + food);
        System.out.println("your total is $" + total);


    }
}
