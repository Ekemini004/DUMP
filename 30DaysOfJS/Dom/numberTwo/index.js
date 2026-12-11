
let count = 0;
const countStopper = 10;
const maximum = 10;


document.getElementById("counter-btn").onclick = function(){

    if(count === maximum){
    count = countStopper;
}else{

    count+=1;
    document.getElementsByClassName("value")[0].innerText = count;

}


    
}

document.getElementById("reset-btn").onclick = function(){
    count = 0;
   document.getElementsByClassName("value")[0].innerText = count;


}

