import java.util.Scanner;
import java.util.ArrayList;
public class ProgrammableButton {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] Button = {"off", "off-auto", "on", "on-auto"};  //would refer to each as 0,1,2,3,4
        int userChoice = 0;
        int count = 0;
        boolean running = true;

        while (running) {

            String ButtonInterface = """
                    
                     Abeg enter 1 to press
                    ════════════════════════════════
                           ProgrammableButton
                    ════════════════════════════════
                          1. Press
                          2. turnofflight
                    ════════════════════════════════
                    
                    """;

            System.out.println(ButtonInterface);
            userChoice = input.nextInt();

            switch (userChoice) {
                case 1 -> {
                    count = Press(count, Button);
                    count++;

                }

                case 2 ->{
                    running = false;
                }

            }


            //now the issue is when it gets to the end of the array it should go to off again, i want to try array list so it won't give me out of bounds

        }





    }



    public static int Press(int counterNumber, String[]userArray){
        if (counterNumber < userArray.length) {
            System.out.println(userArray[counterNumber]);
        }else { counterNumber = 0;
                System.out.println(userArray[counterNumber]);
        }

        return counterNumber;

    }













}