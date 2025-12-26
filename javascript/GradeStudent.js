const input = require("prompt-sync")();
 let numberOfPassed = 0;
 let numberOfFailed = 0;
 while(numberOfPassed + numberOfFailed < 15){
     let score = input("Enter student score: ")
     if(score < 45){
         numberOfFailed++;
     }else{
         numberOfPassed++;
     }
 }
        console.log("Number of passed student is " + numberOfPassed + " and the number of failed student is " + numberOfFailed );
