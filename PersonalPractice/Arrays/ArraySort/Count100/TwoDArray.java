public class TwoDArray{


public static void main(String [] args){


/*int [][] matrix = {

                {1,2,3}, 
                {4,5,6},
                {7,8,9}
            };
*/

int [][] matrix = {

                {1,2,3,4}, 
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16},        
                            
                
            };





//arrayPrinter(matrix);

//printEveryElementOneRowAtATime(matrix);

//printOnlyElementsInTheThirdColumn(matrix);

//printAllRowsFromLeftToRight(matrix);

//printAllRowsFromRightToLeft(matrix);

//printColumnByColumn(matrix);

//printInReverseFromSixteenToOne(matrix);

//printElementsAtEvenIndexes(matrix);

//printElementsAtOddColumnIndexes(matrix);

//printTheSumOfEach(matrix);

//printSumOfEachColumn(matrix);
















}



public static void printSumOfEachColumn(int [][] userArray){

    int sumOfEachColumn = 0;

    for(int index = 0; index <= userArray.length-1; index++){

        for(int count = 0; count <= userArray[index].length-1; count++){

           sumOfEachColumn += userArray[count][index]; 


        }

            System.out.printf("%d ", sumOfEachColumn);
            sumOfEachColumn = 0;

    }





}




    public static void printMainDiagonalOfTheMatrix(int [][] userArray){

    







    }






























    public static void printOnlyElementsInTheThirdColumn(int [][] usersArray){

        //int index = 2;

    for(int count = 3; count <= usersArray.length-1; count++){

            System.out.printf("%d ",usersArray[count][2]);



    }

    System.out.println();


    }



    public static void printAllRowsFromRightToLeft(int [][] userArray){

    for(int count = 0; count < userArray.length; count++){

          for(int index = userArray[count].length-1; index >= 0; index--){

                System.out.printf("%d ", userArray[count][index]);

            }

            System.out.println();

        }

        

}



public static void printInReverseFromSixteenToOne(int [][] userArray){

    for(int count = userArray.length-1; count >= 0; count--){

        for(int index = userArray[count].length-1; index >= 0; index--){

            System.out.printf("%d ", userArray[count][index]);


        }

            System.out.println();

    }




}








    public static void printTheRowsFromBottomToTop(int [][] usersArray){


        for(int count = usersArray.length-1; count >= 0; count--){

            for(int index = 0; index <= usersArray[count].length-1; index++){

             System.out.printf("%d ", usersArray[count][index]);   


            }

            System.out.println();

        }




}





public static void printColumnByColumn(int [][] usersArray){

    for(int count = 0; count <= usersArray.length-1; count++){

            for(int index = 0; index <= usersArray[count].length-1; index++){

                
                System.out.printf("%d ",usersArray[index][count]);


            }

               
            System.out.println();

    }


}






    public static void printElementsAtEvenIndexes(int [][] userArray){

        for(int count = 0; count <= userArray.length-1; count++){

            for(int index = 0; index <= userArray[count].length-1; index++){

                if(count % 2 > 0) continue;
                
                System.out.printf("%d ",userArray[count][index]);

            }

                System.out.println();

        }




}




public static void printElementsAtOddColumnIndexes(int [][] userArray){

    for(int count = 0; count <= userArray.length-1; count++){

        for(int index = 0; index <= userArray[count].length-1; index++){

            if(index % 2 == 0) continue;
            
                System.out.printf("%d ",userArray[count][index]);

        }


            System.out.println();

    }



}




public static void printTheSumOfEach(int [][] userArray){

    int sumOfEachRow = 0;

    for(int count = 0; count <= userArray.length-1; count++){

        for(int index = 0; index <= userArray[count].length-1; index++){

                sumOfEachRow += userArray[count][index];
                

            

        }

        System.out.printf("%d ",sumOfEachRow);
        sumOfEachRow = 0;


    }






}












    public static void printEveryElementOneRowAtATime(int [][] userArray){

    for(int count = 0; count <= userArray.length-1; count++){

            
        for(int index = 0; index <= userArray[count].length-1; index++){


            System.out.printf("%d ", userArray[count][index]);



        }

            System.out.println();

    }



}









    public static void arrayPrinter(int [][] userArray){

    int count = 1;

    for(int index = 0; index <= userArray[count].length-1; index++){

        

        System.out.printf("%d ", userArray[count][index]);



        }


      System.out.println();   

        

    }








}
