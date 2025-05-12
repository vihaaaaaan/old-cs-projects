// Write your code here.
const mines = [];
const board = document.querySelector("#board");

const placeMines = () => {
    
}

for (let r = 0; r < 5; r++) {
    mines.push([]);
  for (let c = 0; c < 5; c++) {
    const tile = { cell: document.createElement("div"), mark: "", r, c };
    mines[r].push(tile);
    board.append(tile.cell);
    tile.cell.onclick = (e) => {
        if (tile.mark === "💣"){

        }
    }
  }
}
