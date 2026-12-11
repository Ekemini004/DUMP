

public class MergeArray{



public static void main(String [] args){


int [] nums = {1, 2, 4};
int [] numsTwo = {1, 3, 4};
int [] numsThree = {1,2,4,1,3,4};

//int n = nums.length 

    int [] array = sortThis(MergeThis(nums, numsTwo));
    
    for(int index = 0; index <= array.length-1; index++){

        System.out.printf("%d ", array[index]);

    }
    
    //int [] arrayTwo = sortThis(numsThree);

        //for(int indexTwo = 0; indexTwo <= array.length-1; indexTwo++){

        //System.out.printf("%d ", array[indexTwo]);

    //}
    



}




public static int [] MergeThis(int [] userArray, int [] userArrayTwo){

    int newLength = userArray.length + userArrayTwo.length;

    int [] newNums = new int [newLength];

    for(int index = 0; index <= newLength-1; index++){


            if(index < userArray.length) newNums[index] = userArray[index];
            
            
                                
            }



       for(int indexTwo = 0; indexTwo <= newLength-1; indexTwo++){

                        if(indexTwo > userArray.length-1 ){ //or old array length

                            newNums[indexTwo] = userArrayTwo[indexTwo-userArray.length];

                          }

                    }


     //for(int indexThree = 0; indexThree < newNums.length; indexThree++){

        //System.out.printf("%d, ",newNums[indexThree]);


        //}  


        return newNums;
    }




    
  public static int [] sortThis (int [] arrayFromUser){

       int temp = 0;
        
       for(int index = 0; index <= arrayFromUser.length-1; index++){

        

                for(int indexTwo = index + 1; indexTwo <= arrayFromUser.length-1; indexTwo++){

                    if (arrayFromUser[indexTwo] < arrayFromUser[index]){

            
                           
                            temp = arrayFromUser[indexTwo];
                            arrayFromUser[indexTwo] = arrayFromUser[index];
                            arrayFromUser[index] = temp;
                        
                           


                        }
                    

                }





       }



        return arrayFromUser;


     }
















}
