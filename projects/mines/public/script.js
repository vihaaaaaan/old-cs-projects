// Write your code here.
const mines = [];
let mult = 1
let wage = 0
let mon = 500
const board = document.querySelector("#board");
const money = document.querySelector("#money");
const multi = document.querySelector("#multi")
document.querySelector('#wager').onchange = (e) => {
wage=e.target.value
console.log(wage)
}

document.querySelector('#cashOut').onclick = (e) => {
  money.innerText=mon+(wage*mult)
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
        mult=0
        multi.innerText=mult
      } else {
        tile.cell.innerText = "💎";
        mult=mult*2
        multi.innerText=mult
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

