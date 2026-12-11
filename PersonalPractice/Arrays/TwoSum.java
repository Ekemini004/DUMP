public class TwoSum{

public static void main(String [] args){

final int target = 9;
int [] numbers = {2, 3, 11, 15, 7};
int edgeCaseValue = -1;

for(int index = 0; index < numbers.length; index++){


    for(int indexTwo = index + 1; indexTwo < numbers.length; indexTwo++){

        if((numbers[index] + numbers[indexTwo]) == target){

        System.out.printf("%n[%d, %d]", index, indexTwo);

        }



 }




}






//where do i need to put the other conditon in such a way that if it is not equal to target, print 0, ONCE









}





}
