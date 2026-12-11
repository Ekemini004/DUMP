public class sth{


    public static void main(String [] args){


        int [][] numbers = {  {1, 2, 3},

                              {4, 5, 6},

                              {7, 8, 9}
                                
                              };  
                                

                                 

        int [][] array = reverseArray(numbers);

        for(int index = 0; index < array.length-1; index++){

                   for(int indexTwo = 0; indexTwo < array.length-1; indexTwo++){

                        System.out.printf("%d ", array[index][indexTwo]);

                }

            

        }

        


        






    }


    public static int [][] reverseArray(int [][] userArray){

    int n = userArray.length;
    int temp = 0;

    for(int index = 0; index <= userArray.length-1; index++){


        for(int indexTwo = 0; indexTwo <= userArray[index].length-1 ; indexTwo++){


            //swapping 1st and last. but would it work for other arrays
            if(indexTwo == 0){

                temp = userArray[index][indexTwo];
                
                userArray[index][indexTwo] =  userArray[index][indexTwo + userArray[index].length-1];

                userArray[index][indexTwo + userArray[index].length-1] = temp;

            }
            
            //System.out.printf("%d",userArray[index][indexTwo]);
            

            


            }



            

        }

            return userArray;

        
    }



    
    




}
