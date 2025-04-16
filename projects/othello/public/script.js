const setMark = (tile, mark) => {
  tile.mark = mark;
  tile.cell.innerText = mark;
};

const inBounds = (r, c) => {
  return r < othelo.length && r >= 0 && c < othelo.length && c >= 0;
};

const othelo = [];
let turn = 0;
const board = document.querySelector("#board");

const flipL = (tile, mark, tiles) => {
  const toFlip = [];
  for (let i = tile.c - 1; inBounds(tile.r, i); i--) {
    if (othelo[tile.r][i].mark === "") {
      return;
    } else if (othelo[tile.r][i].mark === mark) {
      return;
    } else if (othelo[tile.r][i].mark !== mark) {
      for (let j = tile.c - 1; inBounds(tile.r, j); j--) {
        if (othelo[tile.r][j].mark === "") {
          return;
        } else if (othelo[tile.r][j].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othelo[tile.r][j]);
        }
      }
    }
    return;
  }
};

const flipR = (tile, mark, tiles) => {
  const toFlip = [];
  for (let i = tile.c + 1; inBounds(tile.r, i); i++) {
    if (othelo[tile.r][i].mark === "") {
      return;
    } else if (othelo[tile.r][i].mark === mark) {
      return;
    } else if (othelo[tile.r][i].mark !== mark) {
      for (let j = tile.c + 1; inBounds(tile.r, j); j++) {
        if (othelo[tile.r][j].mark === "") {
          return;
        } else if (othelo[tile.r][j].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othelo[tile.r][j]);
        }
      }
    }
    return;
  }
};

const flipD = (tile, mark, tiles) => {
  const toFlip = [];
  for (let i = tile.r + 1; inBounds(i, tile.c); i++) {
    if (othelo[i][tile.c].mark === "") {
      return;
    } else if (othelo[i][tile.c].mark === mark) {
      return;
    } else if (othelo[i][tile.c].mark !== mark) {
      for (let j = tile.r + 1; inBounds(j, tile.c); j++) {
        if (othelo[j][tile.c].mark === "") {
          return;
        } else if (othelo[j][tile.c].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othelo[j][tile.c]);
        }
      }
    }
    return;
  }
};

const flipU = (tile, mark, tiles) => {
  const toFlip = [];
  for (let i = tile.r - 1; inBounds(i, tile.c); i--) {
    if (othelo[i][tile.c].mark === "") {
      return;
    } else if (othelo[i][tile.c].mark === mark) {
      return;
    } else if (othelo[i][tile.c].mark !== mark) {
      for (let j = tile.r - 1; inBounds(j, tile.c); j--) {
        if (othelo[j][tile.c].mark === "") {
          return;
        } else if (othelo[tile.c][j].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othelo[j][tile.c]);
        }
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
  othelo.push([]);
  for (let c = 0; c < 8; c++) {
    const tile = { cell: document.createElement("div"), mark: "", r, c };
    othelo[r].push(tile);
    board.append(tile.cell);
    tile.cell.onclick = (e) => {
      const mark = turn % 2 === 0 ? "⚪️" : "⚫️";
      const tiles = [];
      flipR(tile, mark, tiles);
      flipL(tile, mark, tiles);
      flipD(tile, mark, tiles);
      flipU(tile, mark, tiles);
      if (tile.cell.innerText === "" && tiles.length > 0) {
        flipTiles(tiles, mark);
        setMark(tile, mark);
        turn++;
      }
    };
  }
}

setMark(othelo[3][3], "⚪️");
setMark(othelo[3][4], "⚫️");
setMark(othelo[4][3], "⚫️");
setMark(othelo[4][4], "⚪️");
