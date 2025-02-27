// Get the board element.
const ticTacToe = [
  ['', '', ''],
  ['', '', ''],
  ['', '', ''],
];


let turn = 0;
const board = document.querySelector("#board");
for (let r = 0; r < 3; r++) {
  for (let c = 0; c < 3; c++) {
    const cell = document.createElement('div');
    cell.onclick = (e) => {
      if (!(cell.innerText === "x" || cell.innerText === "o")) {
        if (turn % 2 === 0) {
          cell.innerText = 'x'
        } else {
          cell.innerText = "o"
        }
        turn++
        ticTacToe[r][c] = cell.innerText;
        console.log(ticTacToe)
        checkForWinner()
      }

    }
    board.append(cell);
  }
}

const checkForWinner = () => {
  for (let i = 0; i < 3; i++) {
    if (ticTacToe[i][0] === "x" && ticTacToe[i][1] === "x" && ticTacToe[i][2] === "x") {
      win.innerText = "X Wins!"
    }
  }
  for (let j = 0; j < 3; j++) {
    if (ticTacToe[0][j] === "x" && ticTacToe[1][j] === "x" && ticTacToe[2][j] === "x") {
      win.innerText = "X Wins!"
    }
  }
  if (ticTacToe[0][0] === "x" && ticTacToe[1][1] === "x" && ticTacToe[2][2] === "x") {
    win.innerText = "X Wins!"
  }
  if (ticTacToe[0][2] === "x" && ticTacToe[1][1] === "x" && ticTacToe[2][0] === "x") {
    win.innerText = "X Wins!"
  }
  for (let h = 0; h < 3; h++) {
    if (ticTacToe[h][0] === "o" && ticTacToe[h][1] === "o" && ticTacToe[h][2] === "o") {
      win.innerText = "O Wins!"
    }
  }
  for (let g = 0; g < 3; g++) {
    if (ticTacToe[0][g] === "o" && ticTacToe[1][g] === "o" && ticTacToe[2][g] === "o") {
      win.innerText = "O Wins!"
    }
  }
  if (ticTacToe[0][0] === "o" && ticTacToe[1][1] === "o" && ticTacToe[2][2] === "o") {
    win.innerText = "O Wins!"
  }
  if (ticTacToe[0][2] === "o" && ticTacToe[1][1] === "o" && ticTacToe[2][0] === "o") {
    win.innerText = "O Wins!"
  }
}

// for (let i = 0; i < 9; i++) {
//   const cell = document.createElement("div");
//   const clicker = () => {
//     if (!(cell.innerText === "x" || cell.innerText === "o")) {
//       if (turn % 2 === 0) {
//         cell.innerText = 'x'
//       } else {
//         cell.innerText = "o"
//       }
//       turn++
//     }
//   };
//   board.append(cell);
//   cell.onclick = clicker;
// }


// Now implement a tic tac toe game where you can click on the squares in the
// board to play.
