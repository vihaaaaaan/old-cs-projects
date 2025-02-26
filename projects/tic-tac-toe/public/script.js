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
      }
      ticTacToe[r][c] = cell.innerText;
      console.log(ticTacToe)
    }
    board.append(cell);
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
