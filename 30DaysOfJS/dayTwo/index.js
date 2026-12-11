let challenge = " 30 days of JavaScript ";
let challengeTwo = 'Facebook, Google, Microsoft, Apple, IBM, Oracle, Amazon' ;
let challengeThree = '30 days of JavaScript';
console.log(challenge);

console.log(challenge.length);
console.log(challenge.toUpperCase());
console.log(challenge.toLowerCase());
console.log(challenge.substr(3, 4));
console.log(challenge.includes("Script"));
console.log(challenge.split());
console.log(challenge.split(' '));
console.log(challengeTwo.split(','));

console.log(challenge.replace('JavaScript', 'Python'));

console.log(challenge.charAt(15));
console.log(challenge.charCodeAt(11));
console.log(challenge.indexOf('a'));
let word = 'You cannot end a sentence with because because because is a conjunction';
console.log(word.indexOf('because'));
console.log(word.lastIndexOf('because'));
console.log(word.search("because"));
console.log(challenge);
console.log(challenge.trim());
console.log(challenge.startsWith(" "));
console.log(challenge.endsWith(" "))
console.log(challenge.match(/a/gi));
let wordd = ''
console.log(wordd.concat('30 days of', 'javascript'));
console.log(challenge.repeat(2));

console.log("The quote \'There is no exercise better for the heart than reaching down and lifting people up.'\ by John Holmes teaches us to help one another.");
console.log("Love is not patronizing and charity isn't about pity, it is about love. Charity and love are the same -- with charity you give love, so don't just give money but reach out your hand instead.");
if(typeof Number('10') === typeof 10){
    console.log('it is, cool!')
}else{console.log('not equal to 10')};

if(parseFloat('9.8') + 0.2 === 10){
    console.log('it is, yay!');
}else{console.log('it is not, chai!')}


if('python'.includes('on') & 'jargon'.includes('on')){
    console.log('yes, on is in both');
}


console.log(Math.round((Math.random()*51)+50));
console.log(Math.round((Math.random()*256)));
let exampleword ='Javascript';
console.log(exampleword.charAt(Math.round(Math.random()*11)));

console.log('1\t1\t1');
console.log('')

let worddd = "You cannot end a sentence with because because because is a conjunction";
console.log(worddd.substr(31, 24));

let levelThree = 'Love is the best thing in this world. Some found their love and some are still looking for their love.'
let n = levelThree.match(/love/gi);
console.log(n.length);


