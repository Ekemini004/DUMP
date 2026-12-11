import java.util.Scanner;

public class ArrayInputCollector{

    public static void main(String [] args ){

    Scanner input = new Scanner(System.in);

    int [] numbers = new int [6];

    for(int index = 0; index < numbers.length; index++){

        System.out.println("enter a number: ");
        int userInput = input.nextInt();

        numbers[index] = userInput;   

       
    }

    


    for(int index = 0; index < numbers.length; index++){
            
            

            System.out.printf("%d, ", numbers[index]);
        }

           








    }


}
