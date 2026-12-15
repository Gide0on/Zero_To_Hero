const prompt = require("prompt-sync")();
let Rows;
let Symbols;

prompt  ("Enter number of rows:  ");
Rows = parseInt(prompt());

prompt ("Enter a symbol you want to display:  ");
Symbols = prompt();

for (rowCount= 0; rowCount< Rows; rowCount++){
    for (colCount= 0; colCount < rowCount; colCount++){

    }
console.log (Symbols);
}

