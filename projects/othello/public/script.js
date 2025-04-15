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

const legalL = (tile, mark) => {
  for (let i = tile.c - 1; inBounds(tile.r, i); i--) {
    if (othelo[tile.r][i].mark === "") {
      return false;
    } else if (othelo[tile.r][i].mark === mark) {
      return false;
    } else if (othelo[tile.r][i].mark !== mark) {
      for (let j = tile.c - 1; inBounds(tile.r, j); j--) {
        if (othelo[tile.r][j].mark === "") {
          return false;
        } else if (othelo[tile.r][j].mark === mark) {
          return true;
        }
      }
    }
    return false;
  }
};

const legalD = (tile, mark) => {
  for (let i = tile.r + 1; inBounds(tile.c, i); i++) {
    if (othelo[tile.c][i].mark === "") {
      return false;
    } else if (othelo[tile.c][i].mark === mark) {
      return false;
    } else if (othelo[tile.c][i].mark !== mark) {
      for (let j = tile.r + 1; inBounds(tile.c, j); j++) {
        if (othelo[tile.c][j].mark === "") {
          return false;
        } else if (othelo[tile.c][j].mark === mark) {
          return true;
        }
      }
    }
    return false;
  }
};

const legalU = (tile, mark) => {
  for (let i = tile.r - 1; inBounds(tile.c, i); i--) {
    if (othelo[tile.c][i].mark === "") {
      return false;
    } else if (othelo[tile.c][i].mark === mark) {
      return false;
    } else if (othelo[tile.c][i].mark !== mark) {
      for (let j = tile.r - 1; inBounds(tile.c, j); j--) {
        if (othelo[tile.c][j].mark === "") {
          return false;
        } else if (othelo[tile.c][j].mark === mark) {
          return true;
        }
      }
    }
    return false;
  }
};

const flipR = (tile, mark, tiles) => {
  const toFlip = []
  for (let i = tile.c + 1; inBounds(tile.r, i); i++) {
    if (othelo[tile.r][i].mark === "") {
      return
    } else if (othelo[tile.r][i].mark === mark) {
      return
    } else if (othelo[tile.r][i].mark !== mark) {
      for (let j = tile.c + 1; inBounds(tile.r, j); j++) {
        if (othelo[tile.r][j].mark === "") {
          return
        } else if (othelo[tile.r][j].mark === mark) {
          // push collected tiles onto argument array
          return
        } else {
          tiles.push(othelo[tile.r][j]);
        }
      }
    }
    return
  }
};

const flipTiles = (tiles, mark) => {
  for (let i = 0; i < tiles.length; i++) {
    setMark(tiles[i], mark);
  }
}

  for (let r = 0; r < 8; r++) {
    othelo.push([]);
    for (let c = 0; c < 8; c++) {
      const tile = { cell: document.createElement("div"), mark: "", r, c };
      othelo[r].push(tile);
      board.append(tile.cell);
      tile.cell.onclick = (e) => {
        const mark = turn % 2 === 0 ? "⚪️" : "⚫️";
        const toFlip = [];
        flipR(tile, mark, toFlip);
        if (tile.cell.innerText === "" && toFlip.length > 0) {
          flipTiles(toFlip, mark);
          if (turn % 2 === 0) {
            setMark(tile, "⚪️");
          } else {
            setMark(tile, "⚫️");
          }
          turn++;


        }
      };

    }
  };

setMark(othelo[3][3], "⚪️");
setMark(othelo[3][4], "⚫️");
setMark(othelo[4][3], "⚫️");
setMark(othelo[4][4], "⚪️");
