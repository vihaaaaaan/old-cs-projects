const whiteCounter = document.querySelector("#scoreCounter1");
const blackCounter = document.querySelector("#scoreCounter2");
const whiteTurn = document.querySelector("#whiteArrow");
const blackTurn = document.querySelector("#blackArrow");
const gameOn = document.querySelector("#game");
let blackScore = 0;
let whiteScore = 0;

const whosTurn = (turn) => {
  if (turn === "⚪️") {
    whiteTurn.hidden = true;
    blackTurn.hidden = false;
  } else {
    whiteTurn.hidden = false;
    blackTurn.hidden = true;
  }
};

const setMark = (tile, mark) => {
  tile.mark = mark;
  tile.cell.innerText = mark;
};

const inBounds = (r, c) => {
  return r < othello.length && r >= 0 && c < othello.length && c >= 0;
};

const won = (othello) => {
  if (whiteScore + blackScore === 63) {
    if (whiteScore > blackScore) {
      gameOn.innerText = "White Wins!!";
    } else if (whiteScore === blackScore) {
      gameOn.innerText = "Tie Game!!";
    } else {
      gameOn.innerText = "Black Wins!!";
    }
  }
};

const othello = [];
let turn = 0;
const board = document.querySelector("#board");

const getScore = (grid) => {
  const score = { white: 0, black: 0 };
  for (let r = 0; r < grid.length; r++) {
    for (let c = 0; c < grid[0].length; c++) {
      if (grid[r][c].mark === "⚪️" || grid[r][c].mark === "⚫️") {
        if (grid[r][c].mark === "⚪️") {
          score.white++;
        } else if (grid[r][c].mark === "⚫️") {
          score.black++;
        }
      }
    }
  }
  console.log(score);
  whiteCounter.innerText = score.white;
  whiteScore = score.white;
  blackCounter.innerText = score.black;
  blackScore = score.black;
};

const flipL = (tile, mark, tiles) => {
  const toFlip = [];
  for (let i = tile.c - 1; inBounds(tile.r, i); i--) {
    if (othello[tile.r][i].mark === "") {
      return;
    } else if (othello[tile.r][i].mark === mark) {
      return;
    } else if (othello[tile.r][i].mark !== mark) {
      for (let j = tile.c - 1; inBounds(tile.r, j); j--) {
        if (othello[tile.r][j].mark === "") {
          return;
        } else if (othello[tile.r][j].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othello[tile.r][j]);
        }
      }
    }
    return;
  }
};

const flipR = (tile, mark, tiles) => {
  const toFlip = [];
  for (let i = tile.c + 1; inBounds(tile.r, i); i++) {
    if (othello[tile.r][i].mark === "") {
      return;
    } else if (othello[tile.r][i].mark === mark) {
      return;
    } else if (othello[tile.r][i].mark !== mark) {
      for (let j = tile.c + 1; inBounds(tile.r, j); j++) {
        if (othello[tile.r][j].mark === "") {
          return;
        } else if (othello[tile.r][j].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othello[tile.r][j]);
        }
      }
    }
    return;
  }
};

const flipD = (tile, mark, tiles) => {
  const toFlip = [];
  for (let i = tile.r + 1; inBounds(i, tile.c); i++) {
    if (othello[i][tile.c].mark === "") {
      return;
    } else if (othello[i][tile.c].mark === mark) {
      return;
    } else if (othello[i][tile.c].mark !== mark) {
      for (let j = tile.r + 1; inBounds(j, tile.c); j++) {
        if (othello[j][tile.c].mark === "") {
          return;
        } else if (othello[j][tile.c].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othello[j][tile.c]);
        }
      }
    }
    return;
  }
};

const flipU = (tile, mark, tiles) => {
  const toFlip = [];
  for (let i = tile.r - 1; inBounds(i, tile.c); i--) {
    if (othello[i][tile.c].mark === "") {
      return;
    } else if (othello[i][tile.c].mark === mark) {
      return;
    } else if (othello[i][tile.c].mark !== mark) {
      for (let j = tile.r - 1; inBounds(j, tile.c); j--) {
        if (othello[j][tile.c].mark === "") {
          return;
        } else if (othello[j][tile.c].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othello[j][tile.c]);
          console.log(toFlip);
        }
      }
    }
    return;
  }
};

const flipRD = (tile, mark, tiles) => {
  const toFlip = [];
  let r = tile.r + 1;
  let c = tile.c + 1;
  if (inBounds(r, c)) {
    if (othello[r][c].mark === "") {
      return;
    } else if (othello[r][c].mark === mark) {
      return;
    } else {
      while (inBounds(r, c)) {
        if (othello[r][c].mark === "") {
          return;
        } else if (othello[r][c].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othello[r][c]);
        }
        r++;
        c++;
      }
    }
    return;
  }
};

const flipLD = (tile, mark, tiles) => {
  const toFlip = [];
  let r = tile.r + 1;
  let c = tile.c - 1;
  if (inBounds(r, c)) {
    if (othello[r][c].mark === "") {
      return;
    } else if (othello[r][c].mark === mark) {
      return;
    } else {
      while (inBounds(r, c)) {
        if (othello[r][c].mark === "") {
          return;
        } else if (othello[r][c].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othello[r][c]);
        }
        r++;
        c--;
      }
    }
    return;
  }
};

const flipRU = (tile, mark, tiles) => {
  const toFlip = [];
  let r = tile.r - 1;
  let c = tile.c + 1;
  if (inBounds(r, c)) {
    if (othello[r][c].mark === "") {
      return;
    } else if (othello[r][c].mark === mark) {
      return;
    } else {
      while (inBounds(r, c)) {
        if (othello[r][c].mark === "") {
          return;
        } else if (othello[r][c].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othello[r][c]);
        }
        r--;
        c++;
      }
    }
    return;
  }
};

const flipLU = (tile, mark, tiles) => {
  const toFlip = [];
  let r = tile.r - 1;
  let c = tile.c - 1;
  if (inBounds(r, c)) {
    if (othello[r][c].mark === "") {
      return;
    } else if (othello[r][c].mark === mark) {
      return;
    } else {
      while (inBounds(r, c)) {
        if (othello[r][c].mark === "") {
          return;
        } else if (othello[r][c].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othello[r][c]);
        }
        r--;
        c--;
      }
    }
    return;
  }
};

const flipTiles = (tiles, mark) => {
  for (let i = 0; i < tiles.length; i++) {
    setMark(tiles[i], mark);
  }
};

for (let r = 0; r < 8; r++) {
  othello.push([]);
  for (let c = 0; c < 8; c++) {
    const tile = { cell: document.createElement("div"), mark: "", r, c };
    othello[r].push(tile);
    board.append(tile.cell);
    tile.cell.onclick = (e) => {
      const mark = turn % 2 === 0 ? "⚪️" : "⚫️";
      const tiles = [];
      flipR(tile, mark, tiles);
      flipL(tile, mark, tiles);
      flipD(tile, mark, tiles);
      flipU(tile, mark, tiles);
      flipRD(tile, mark, tiles);
      flipLU(tile, mark, tiles);
      flipLD(tile, mark, tiles);
      flipRU(tile, mark, tiles);
      if (tile.cell.innerText === "" && tiles.length > 0) {
        console.log(tiles);
        flipTiles(tiles, mark);
        setMark(tile, mark);
        whosTurn(mark);
        turn++;
        won(othello);
        getScore(othello);
      }
    };
  }
}

setMark(othello[3][3], "⚪️");
setMark(othello[3][4], "⚫️");
setMark(othello[4][3], "⚫️");
setMark(othello[4][4], "⚪️");
