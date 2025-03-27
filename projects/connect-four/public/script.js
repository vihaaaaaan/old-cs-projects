
// making the array that holds the string values in each cell so we can check win someone wins or if the cell is already taken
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

          // putting in a red token in that cell
          cells[biggest][c].innerText = "🔴"

        } else {

          // putting in a yellow token in that cell
          cells[biggest][c].innerText = "🟡"
        }

        // adding one to the turn variable because you just completed a turn
        turn++

        // appending the spot in the sting array that corrisponds with the cell you just changed
        connect[biggest][c] = cells[biggest][c].innerText;

        //calling all the win checkers twice with the red wins attributes and the yellow wins attributes
        winh("🔴", "red wins")
        winh("🟡", "yellow wins")
        winv("🔴", "red wins")
        winv("🟡", "yellow wins")
        wind("🔴", "red wins")
        wind("🟡", "yellow wins")
        wind1("🔴", "red wins")
        wind1("🟡", "yellow wins")


      }
    }

    //appending the cell to the board
    board.append(cell);
  }
}

//checing the horezontal wins
const winh = (piece, msg) => {

  //looping through the 6 rows where the 4 in a row could be
  for (let i = 0; i < 6; i++) {

    //looping throug the 4 possible collums where the four in a row could start
    for (let c = 0; c < 4; c++) {

      //checking that the 3 after and that cell itself all have the same token
      if (connect[i][c + 0] === piece &&
        connect[i][c + 1] === piece &&
        connect[i][c + 2] === piece &&
        connect[i][c + 3] === piece) {

        //changing the win text to red wins or yellow wins
        win.innerText = msg;
      }
    }
  }
}

//checing the verticle wins
const winv = (piece, msg) => {


  for (let i = 0; i < 7; i++) {
    for (let r = 0; r < 3; r++) {
      if (connect[r + 0][i] === piece &&
        connect[r + 1][i] === piece &&
        connect[r + 2][i] === piece &&
        connect[r + 3][i] === piece) {
        win.innerText = msg
      }
    }
  }
}

const wind = (piece, msg) => {
  for (let r = 0; r < 3; r++) {
    for (let c = 0; c < 4; c++) {
      if (connect[r + 0][c + 0] === piece &&
        connect[r + 1][c + 1] === piece &&
        connect[r + 2][c + 2] === piece &&
        connect[r + 3][c + 3] === piece) {
        win.innerText = msg;
      }
    }
  }
}

const wind1 = (piece, msg) => {
  for (let r = 5; r > 2; r--) {
    for (let c = 0; c < 4; c++) {
      if (connect[r - 0][c + 0] === piece &&
        connect[r - 1][c + 1] === piece &&
        connect[r - 2][c + 2] === piece &&
        connect[r - 3][c + 3] === piece) {
        win.innerText = msg;
      }
    }
  }
}



