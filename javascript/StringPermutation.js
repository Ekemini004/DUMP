

// how do i find the permutaions of all the letters

//say they are abc-- 012 of course.
let word = "abc";
let temp = "";
new_array = []

function StringPermutation(usersWord){
    new_array.push(usersWord);

    for(let index = 0; index < usersWord.length; index++){

         //temp += usersWord[index].toUpperCase();
        
       for(let indexTwo = 0; indexTwo < usersWord.length; indexTwo++){
        
             if(usersWord[index].toUpperCase() === usersWord[indexTwo].toUpperCase()){

                    temp += usersWord[indexTwo].toUpperCase();
        
                };
             temp += usersWord[indexTwo+1];

        }
        
        new_array.push(temp);
        temp = "";

    }



    return new_array;
}

console.log(StringPermutation(word));
