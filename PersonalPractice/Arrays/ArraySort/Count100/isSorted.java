public class isSorted{


    public static void main(String [] args){

    int [] nums = {6, 7, 34, 89 ,12};

    int [] numbers = {2, 4, 6, 8, 10};

    System.out.println(isArraySorted(nums));



    }






    


    public static boolean isArraySorted(int [] usersArray){


    int count = 0;
    boolean isItSorted = true;
    int smallest = usersArray[0];
    
    for(int index = 0; index <= usersArray.length-1; index++){

        if(index == usersArray.length-1) break;

       if(usersArray[index + 1] > usersArray[index] ){


           count++;


        } 

        
    

    }

    System.out.println(count);

    if(count == usersArray.length-1) isItSorted = true; 
    else isItSorted = false; 
        

        

    return isItSorted;
    

}
































}
