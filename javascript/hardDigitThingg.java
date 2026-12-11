import java.util.Scanner;

public class hardDigitThingg{

    public static void main(String [] args){

    Scanner input = new Scanner(System.in);

    //int sumOfDigits = 0;

    System.out.println("enetr a number: ");

    String userInput = input.next();

    
    System.out.println(hardDigitThingg.addEachDigit(userInput));
    
    




    }






   public static String addEachDigit(String userNumber){

    int sumOfDigits = 0;

    if(userNumber.length()- 1 > 0){

        
        for(int index = 0; index <= userNumber.length()-1; index++){

        sumOfDigits += (userNumber.charAt(index)-'0');

        }

  
        
    }

   return "" + sumOfDigits;

    }


 


}
