public class MultipleNumbers{

    public static void main(String...arg){
        int number = 10;
        
        for(int index = 1; index <= number; index++){
            
            if(index % 2 == 0){

                for(int count =0; count <=5; count++){
                    System.out.print(index + " ");
                }
                
                System.out.println(" ");

            }
        }
         
//    }

}
