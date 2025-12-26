const input = require("prompt-sync")();
let numberOfAsterics = input("Enter the number of asterics: ");
        for(let count = 1; count <=numberOfAsterics; count++ ){
            let stars = "";
            for(let index = 1;index<=count;index++){
                stars+="* ";
            }
            console.log(stars)
        }

