import java.util.Scanner;
public class NumberDivisor{
public static void main(String [] args){
Scanner input = new Scanner(System.in);


System.out.println("Enter a number");
int userNumber = input.nextInt();
int index = 2;

while(userNumber > 0){
    if (userNumber % index == 0){
    userNumber = userNumber / index; 
    System.out.println(index);}
    else 
    index++;
    
 
}



}

}
