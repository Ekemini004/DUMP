import java.util.Arrays;
import java.util.ArrayList;
import java.util.Scanner;

public class IndomieCafe{

    static String[] items = {"Indomie Suya", "Indomie Afang", "Indomie Amala", "Indomie Ewedu", "Indomie Gbegiri"};

        static long[] price = {45000, 30000, 20000, 35000, 75000};

        static int[] quantity = {5, 4, 3, 12, 10};

        static ArrayList <String> customerCart = new ArrayList <> ();
    
        static ArrayList <Integer> customerItemsQuantity = new ArrayList <> ();
    
        static ArrayList <Long> customerItemsPrice = new ArrayList <> ();
        


    public static void main(String [] args){

        Scanner input = new Scanner(System.in);

        displayCafeMenu();

        print("place order" + "\nEnter order Number: ");
        int orderItemNumber = input.nextInt();


        print("Enter quantity: ");
        int quantity = input.nextInt();

        
        String output = placeOrder(orderItemNumber, quantity);

        print(customerCart);
        print(customerItemsQuantity);
        print(customerItemsPrice);

        print(output);
        displayCafeMenu();

    }


    public static void reduceSaleItem(int choice, int itemQuantity){
    
        quantity[choice] -= itemQuantity;
    }


    public static String placeOrder(int choice, int quantity){
        
        choice -=1;
        customerCart.add(items[choice]);
        customerItemsQuantity.add(quantity);
        customerItemsPrice.add(price[choice] * quantity);

        reduceSaleItem(choice, quantity);
        return "order placed successfully";
    }

    
    public static void displayCafeMenu(){

        String cafeMenu = """

                Welcome to IndomieCafe Lagos

                Our Available Items are:

            """;
        print(cafeMenu);
        for(int index = 0; index < items.length; index++){
            print(index + 1 +". " +"\t" + items[index]  + "\t" + price[index] + "\t" + quantity[index] +"\t\n ");
        }


    }


    public static void print(Object value){
        System.out.println(value);
    }




}
