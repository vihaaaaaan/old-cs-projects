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

let turn = 0 // making the turn variable
const board = document.querySelector("#board"); //bringing the board element into js from the html
for (let r = 0; r < 6; r++) { // goes through each row
  let row = []
  cells.push(row)
  for (let c = 0; c < 7; c++) { // goes through each collom in that row
    const cell = document.createElement('div'); // making the cells in js using div in html
    row.push(cell)
    cell.onclick = (e) => { // making a function that is called when you click a cell
      if (cell.innerText === "") {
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
        redWin()
        redWin1()
        redWin2()
        redWin3()
        yelWin()
        yelWin1()
        yelWin2()
        yelWin3()
      }
    }
    board.append(cell); // creating all these cells in the board
  }
}
const win = document.querySelector("#winner")

const redWin = () => {
  for (let i = 0; i < 6; i++) {
    if (connect[i][0] === "🔴" &&
      connect[i][1] === "🔴" &&
      connect[i][2] === "🔴" &&
      connect[i][3] === "🔴") {
      win.innerText = "red wins";
    }
  }
}
const redWin1 = () => {
  for (let i = 0; i < 6; i++) {
    if (connect[i][1] === "🔴" &&
      connect[i][2] === "🔴" &&
      connect[i][3] === "🔴" &&
      connect[i][4] === "🔴") {
      win.innerText = "red wins";
    }
  }
}
const redWin2 = () => {
  for (let i = 0; i < 6; i++) {
    if (connect[i][2] === "🔴" &&
      connect[i][3] === "🔴" &&
      connect[i][4] === "🔴" &&
      connect[i][5] === "🔴") {
      win.innerText = "red wins";
    }
  }
}
const redWin3 = () => {
  for (let i = 0; i < 6; i++) {
    if (connect[i][3] === "🔴" &&
      connect[i][4] === "🔴" &&
      connect[i][5] === "🔴" &&
      connect[i][6] === "🔴") {
      win.innerText = "red wins";
    }
  }
}

const yelWin = () => {
  for (let i = 0; i < 6; i++) {
    if (connect[i][0] === "🟡" &&
      connect[i][1] === "🟡" &&
      connect[i][2] === "🟡" &&
      connect[i][3] === "🟡") {
      win.innerText = "yellow wins";
    }
  }
}
const yelWin1 = () => {
  for (let i = 0; i < 6; i++) {
    if (connect[i][1] === "🔴" &&
      connect[i][2] === "🔴" &&
      connect[i][3] === "🔴" &&
      connect[i][4] === "🔴") {
      win.innerText = "red wins";
    }
  }
}
const yelWin2 = () => {
  for (let i = 0; i < 6; i++) {
    if (connect[i][2] === "🔴" &&
      connect[i][3] === "🔴" &&
      connect[i][4] === "🔴" &&
      connect[i][5] === "🔴") {
      win.innerText = "red wins";
    }
  }
}
const yelWin3 = () => {
  for (let i = 0; i < 6; i++) {
    if (connect[i][3] === "🔴" &&
      connect[i][4] === "🔴" &&
      connect[i][5] === "🔴" &&
      connect[i][6] === "🔴") {
      win.innerText = "red wins";
    }
  }
}
