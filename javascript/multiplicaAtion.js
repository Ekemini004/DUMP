
const prompt = require("prompt-sync")();



let userInputType = true

while(userInputType){

let userNumber = Number(prompt("enter a number: "));

if(Number.isNaN(userNumber)){

console.log("please enter a valid number")

}else{

    for(let index = 1; index <= 12; index++){
        
        console.log(`${userNumber} x ${index}  = ${userNumber * index}`);
        userInputType = false

    };



}


}

