
let target = 26

let numbers = [2, 3, 11, 15, 7];

for(let index = 0; index <= numbers.length; index++){

    
    for(let indexTwo = index + 1; indexTwo <= numbers.length; indexTwo++){

         if((numbers[index] + numbers[indexTwo]) == target){

          console.log(index, indexTwo)              
            

        }


    }    



}
