public class SeventyEight{


        public static void main(String [] args){

            int [] nums = {23, 45, 78, 56, 23};  
                      
            System.out.println(addTwo(nums));  



        }




    public static int addTwo(int [] userArray){

    int sumOfEvenIndex = 0;

    int sumOfOddIndex = 0;

    
     for(int index = 0; index <= userArray.length-1; index++ ){


           if(index % 2 == 0){

            sumOfEvenIndex += userArray[index];

            }else sumOfOddIndex += userArray[index];


    }  


        return  sumOfEvenIndex - sumOfOddIndex;

    
    }










}
