// Write your code here.
const mines = [];
const board = document.querySelector("#board");
const money = document.querySelector("#money");
document.querySelector('#wager').onchange = (e) => {
console.log(e.target.value)
}

for (let r = 0; r < 5; r++) {
  mines.push([]);
  for (let c = 0; c < 5; c++) {
    const tile = { cell: document.createElement("div"), mark: "", r, c };
    mines[r].push(tile);
    board.append(tile.cell);
    tile.cell.innerText = "🚪";
    tile.cell.onclick = (e) => {
      if (tile.mark === "💣") {
        tile.cell.innerText = "💣";
      } else {
        tile.cell.innerText = "💎";
      }
    };
  }
}

const placeMines = (n) => {
  let count = 0;
  while (count < n) {
    const r = Math.floor(Math.random() * 5);
    const c = Math.floor(Math.random() * 5);
    if (mines[r][c].mark !== "💣") {
      mines[r][c].mark = "💣";
      count++;
    }
  }
};
placeMines(5);
