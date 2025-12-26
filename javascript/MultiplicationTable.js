const input = require("prompt-sync")();
let number = Number(input("Enter a number: "));
for(let count = 1; count <=10; count++ ){
let result = count*number;
console.log(`${number} X ${count} = ${result}`);
}
