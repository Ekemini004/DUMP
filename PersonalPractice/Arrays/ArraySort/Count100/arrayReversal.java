import java.util.Arrays;
public class arrayReversal{



    public static void main(String [] args){


        int [][] nums ={{1,5,4}, {7,9,11}, {8,2,8}};

       // int new_nums = new int [3][3];

       



        

        System.out.println(Arrays.deepToString(rotateMatrix(nums)));

       








        }





    public static int[][] rotateMatrix(int [][] usersArray){

        int[][] new_nums = new int [3][3];

        int pointer = usersArray.length-1;

         for(int index = 0; index<= usersArray.length-1; index++){


                 for(int indexTwo = 0; indexTwo<= usersArray.length-1; indexTwo++){

                    
                    new_nums[index][indexTwo] = usersArray[indexTwo][pointer];


             }

            pointer--;
          

        }
          





        return new_nums;

    }












}
