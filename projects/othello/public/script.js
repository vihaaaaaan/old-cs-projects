const setMark = (tile, mark) => {
  tile.mark = mark;
  tile.cell.innerText = mark;
};

const legalR = (tile) => {
  for (let i = tile.c + 1; inBounds(tile.r,i); i++) {
    if (othelo[tile.r][i].mark === "") {
      return false;
    } else if (othelo[tile.r][i].mark === tile.mark) {
      return false;
    } else if (othelo[tile.r][i].mark !== tile.mark) {
      for (let j = tile.c + 1; inBounds(tile.r,j); j++) {
        if (othelo[tile.r][j].mark === "") {
          return false;
        } else if (othelo[tile.r][j].mark === tile.mark) {
          return true;
        }
      }
    }
    return false;
  }
};

const inBounds = (r, c) => {
  return r < othelo.length && r >= 0 && c < othelo.length && c >= 0;
};

const legalL = (tile) => {
  for (let i = tile.c - 1; inBounds(tile.r,i); i--) {
    if (othelo[tile.r][i].mark === "") {
      return false;
    } else if (othelo[tile.r][i].mark === tile.mark) {
      return false;
    } else if (othelo[tile.r][i].mark !== tile.mark) {
      for (let j = tile.c - 1; inBounds(tile.r,j); j--) {
        if (othelo[tile.r][j].mark === "") {
          return false;
        } else if (othelo[tile.r][j].mark === tile.mark) {
          return true;
        }
      }
    }
    return false;
  }
};

const othelo = [];
let turn = 0;
const board = document.querySelector("#board");
for (let r = 0; r < 8; r++) {
  othelo.push([]);
  for (let c = 0; c < 8; c++) {
    const tile = { cell: document.createElement("div"), mark: "", r, c };
    othelo[r].push(tile);
    board.append(tile.cell);
    tile.cell.onclick = (e) => {
      if (tile.cell.innerText === "" && (legalR(tile) || legalL(tile))) {
        if (turn % 2 === 0) {
          setMark(tile, "⚪️");
        } else {
          setMark(tile, "⚫️");
        }
        turn++;
      }
      }
      console.log(othelo);
    };
  }

setMark(othelo[3][3], "⚪️");
setMark(othelo[3][4], "⚫️");
setMark(othelo[4][3], "⚫️");
setMark(othelo[4][4], "⚪️");
