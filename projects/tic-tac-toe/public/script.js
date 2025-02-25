// Get the board element.


// Fill up the board with 9 cell div. You may want to stick these in an array
// to make it easy to get back to them.
let turn = 0;
const board = document.querySelector("#board");
for (let i = 0; i < 9; i++) {
  const cell = document.createElement("div");
  const clicker = () => {
    if (cell.innerText === "x" || cell.innerText === "o") {
    }
    else if (turn % 2 === 0) {
      cell.innerText = 'x'
      turn++
    } else {
      cell.innerText = "o"
      turn++
    }
  };
  board.append(cell);
  cell.onclick = clicker;
}


// Now implement a tic tac toe game where you can click on the squares in the
// board to play.
