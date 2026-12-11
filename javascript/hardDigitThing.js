const prompt = require("prompt-sync")();

let userInput = prompt("enter a number: ");


console.log(addDigits(userInput));






//if index >= 0;








function addDigits(userNumber){
let sumOfDigits = 0;
let negativeValue = 0;

    if(userNumber.length- 1 > 0){

        if(userNumber[0] === '-'){

        negativeValue = (userNumber[1]-'0') * -1;

    
        
        for(let index = 0; index <= userNumber.length-1; index++){

            if(index > 1){

                negativeValue += userNumber[index]-'0';  
                sumOfDigits = negativeValue;          
               
             }

        }


    } else{

            for(let index = 0; index <= userNumber.length-1; index++){

             sumOfDigits += userNumber[index]-'0';   
        
               
             }

            

    }

    
        return "" + sumOfDigits;


    }else return "" + userNumber;


  



  

}
