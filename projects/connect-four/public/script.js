// Write your code here.

const connect = [ // making the array
  ['', '', '', '', '', '', ''],
  ['', '', '', '', '', '', ''],
  ['', '', '', '', '', '', ''],
  ['', '', '', '', '', '', ''],
  ['', '', '', '', '', '', ''],
  ['', '', '', '', '', '', ''],
];

let cells = []
const win = document.querySelector("#winner")
let turn = 0 // making the turn variable
const board = document.querySelector("#board"); //bringing the board element into js from the html
for (let r = 0; r < 6; r++) { // goes through each row
  let row = []
  cells.push(row)
  for (let c = 0; c < 7; c++) { // goes through each collom in that row
    const cell = document.createElement('div'); // making the cells in js using div in html
    row.push(cell)
    cell.onclick = (e) => { // making a function that is called when you click a cell
      if (cell.innerText === "" && win.innerText === "GAME ON") {
        let biggest = 0//lowest open cell
        for (let i = 0; i < 6; i++) {
          if (connect[i][c] === "") {
            biggest = i
          }
        }
        console.log(biggest)//logging the biggest row that is empty in that collum
        if (turn % 2 === 0) { // Checking if it is a even or odd tern
          cells[biggest][c].innerText = "🔴" // putting in a red token in that cell
        } else {
          cells[biggest][c].innerText = "🟡" // putting in a yellow token in that cell
        }
        turn++ // adding one to the tern variable because you just completed a turn
        connect[biggest][c] = cells[biggest][c].innerText; // appending the spot in the array that corrisponds with the cell you just changed
        console.log(connect) // logging the array of text values in the cells to the console
        console.log(cells) // logging the array of cells to the console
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
    board.append(cell); // creating all these cells in the board
  }
}

const winh = (piece, msg) => {
  for (let i = 0; i < 6; i++) {
    for (let c = 0; c < 4; c++) {
      if (connect[i][c + 0] === piece &&
        connect[i][c + 1] === piece &&
        connect[i][c + 2] === piece &&
        connect[i][c + 3] === piece) {
        win.innerText = msg;
      }
    }
  }
}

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
  for (let r = 0; r < 2; r++) {
    for (let c = 0; c < 3; c++) {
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
  for (let r = 0; r < 2; r++) {
    for (let c = 0; c < 3; c++) {
      if (connect[r + 0][c + 0] === piece &&
        connect[r + 1][c + 1] === piece &&
        connect[r + 2][c + 2] === piece &&
        connect[r + 3][c + 3] === piece) {
        win.innerText = msg;
      }
    }
  }
}



