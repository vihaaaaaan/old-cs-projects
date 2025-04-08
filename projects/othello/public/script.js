const connect = [
    ['', '', '', '', '', '', ''],
    ['', '', '', '', '', '', ''],
    ['', '', '', '', '', '', ''],
    ['', '', '', '', '', '', ''],
    ['', '', '', '', '', '', ''],
    ['', '', '', '', '', '', ''],
];

//making an array for the divs that are the cells in the board
let cells = []

// Get a reference to the win text element in the page so we can change it when someone wins
const win = document.querySelector("#winner")

// making the turn variable
let turn = 0

// Get a reference to the board element in the page so we can add cells to it
const board = document.querySelector("#board");

// loop 6 times for the three rows
for (let r = 0; r < 6; r++) {

    //make a array that represents one row
    let row = []

    //push that row onto the cells
    cells.push(row)

    // goes through the 7 collom in each row
    for (let c = 0; c < 7; c++) {

        // making the cells in js using div in html
        const cell = document.createElement('div');

        //pushing each cell it just made into the cells row
        row.push(cell)

        // making a function that is called when you click a cell
        cell.onclick = (e) => {

            //checking that the cell that was clicked is empty and no one has one the game yet
            if (cell.innerText === "" && win.innerText === "GAME ON") {

                //making a variable to store the lowest row that is empty in the collum that is clicked
                let biggest = 0

                //looping through the 6 rows
                for (let i = 0; i < 6; i++) {

                    //checking if that row is empty and updating the biggest variable with the new lowest empty spot
                    if (connect[i][c] === "") {
                        biggest = i
                    }
                }

                // Checking if it is a even or odd turn using the turn variable; if its even it puts in a red token otherwise a yellow token
                if (turn % 2 === 0) {

                    // putting in a red token in that cell using the cells array that contains the exact divs.
                    cells[biggest][c].innerText = "🔴"

                } else {

                    // putting in a yellow token in that cell using the cells array that contains the exact divs.
                    cells[biggest][c].innerText = "🟡"
                }

                // adding one to the turn variable because you just completed a turn
                turn++

                // appending the spot in the sting array that corrisponds with the cell you just changed
                connect[biggest][c] = cells[biggest][c].innerText;
            }
        }

        //appending the cell to the board
        board.append(cell);
    }
}