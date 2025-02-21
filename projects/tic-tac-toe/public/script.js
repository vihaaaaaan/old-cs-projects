// Get the board element.
const board = document.querySelector('#board');

// Fill up the board with 9 cell div. You may want to stick these in an array
// to make it easy to get back to them.
let turn = 0
for (let i = 0; i < 9; i++) {
  const cell = document.createElement('div');
  if(turn%2===0){
  const assignX = () => {
    cell.innerText = "x"
    turn++
    console.log(turn)
  }
  cell.onclick = assignX

}else{
  const assignO = () => {
    cell.innerText = "o"
    turn++
    console.log(turn)
  }
 
  cell.onclick = assignO
}
  board.append(cell);
}



// Now implement a tic tac toe game where you can click on the squares in the
// board to play.
