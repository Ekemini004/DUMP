import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class AdditionTest{

    @Test //Annotation
    public void testThatSumOfNumbersMethodReturns_TheAdditionOfTwoNumbers(){
        
        Addition addition = new Addition();

        int actual = addition.sumOfTwoNumbers(4, 7);
        int expected = 11;
    
        Assertions.assertEquals(actual, expected);
                
    }


    @Test 
    public void testThatproductOfNumbersMethodReturns_TheprodductOfTwoNumbers(){

        Addition additonvar = new Addition();

        int actualOutcome = additonvar.productOfTwoNumbers(4, 7);
        int expectedOutcome = 28;

        Assertions.assertEquals(actualOutcome, expectedOutcome);
        

      }


    
}
