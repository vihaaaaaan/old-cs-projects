// Write your code here.

let clicked = [];
const mines = [];
let mult = 1;
let wage = 0;
let mon = 500;
document.querySelector("#wager").value = 0;
const board = document.querySelector("#board");
const money = document.querySelector("#money");
const multi = document.querySelector("#multi");

const reset = (mines) => {
  for (let r = 0; r < 5; r++) {
    for (let c = 0; c < 5; c++) {
      mines[r][c].cell.innerText = "🚪";
      mines[r][c].mark = "";
    }
  }
  placeMines(5);
};

document.querySelector("#wager").onchange = (e) => {
  if (e.target.value > mon) {
    e.target.value;
  } else {
    wage = e.target.value;
    mon -= wage;
    money.innerText = mon;
    console.log(wage);
  }
};

const cash = () => {
  if (wage !== 0) {
    mon = mon + wage * mult;
    money.innerText = mon;
    document.querySelector("#wager").value = 0;
    wage = 0;
    mult = 1;
    multi.innerText = 1;
    reset(mines);
    clicked = [];
  }
};

document.querySelector("#cashOut").onclick = cash;

const checkClick = (tile) => {
  for (let i = 0; i < clicked.length; i++) {
    if (tile === clicked[i]) {
      return false;
    }
  }
  return true;
};

for (let r = 0; r < 5; r++) {
  mines.push([]);
  for (let c = 0; c < 5; c++) {
    const tile = { cell: document.createElement("div"), mark: "", r, c };
    mines[r].push(tile);
    board.append(tile.cell);
    tile.cell.innerText = "🚪";
    tile.cell.onclick = (e) => {
      if (checkClick(tile)) {
        if (wage !== 0) {
          if (tile.mark === "💣") {
            tile.cell.innerText = "💣";
            mult = 0;
            multi.innerText = mult;
            cash();
          } else {
            tile.cell.innerText = "💎";
            mult = mult * 2;
            multi.innerText = mult;
            clicked.push(tile);
          }
        }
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
  console.log(mines);
};
placeMines(5);
