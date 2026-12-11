//import java.util.ArrayList;



//ArrayList <Integer> values = new ArrayList <Integer> ();



public class SeventyNine{



    public static void main(String [] args){

    
    
   int [] numbers = {45, 7, 89, 23, 89, 67, 45};
    


    System.out.println(findLargest(numbers));










    }


    public static int findLargest(int [] usersArray){

    int largest = usersArray[0];

    int count = 0;

    int indexOfLargest = 0;

    for(int index = 1; index <= usersArray.length-1; index++ ){

        
            if(usersArray[index] > largest){

                largest = usersArray[index];
                
                 indexOfLargest = index;
                 

                 if(largest == usersArray[index] ) count++;


            }



           if(count > 0) indexOfLargest = usersArray[0];
            

          }


        
        return indexOfLargest;


    }



}
