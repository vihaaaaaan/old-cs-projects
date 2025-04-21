const setMark = (tile, mark) => {
  tile.mark = mark;
  tile.cell.innerText = mark;
};

const inBounds = (r, c) => {
  return r < othello.length && r >= 0 && c < othello.length && c >= 0;
};

const othello = [];
let turn = 0;
const board = document.querySelector("#board");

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
      console.log("got here");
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
  let r = tile.r +1
  let c = tile.c+1

  if(inBounds(r,c)) {
    if (othello[r][c].mark === "") {
      return;
    } else if (othello[r][c].mark === mark) {
      return;
    } else  {
      console.log("got here");
      while (inBounds(r,c)) {
        if (othello[r][c].mark === "") {
          return;
        } else if (othello[r][c].mark === mark) {
          for (let a = 0; a < toFlip.length; a++) {
            tiles.push(toFlip[a]);
          }
        } else {
          toFlip.push(othello[r][c]);
        }
        r+=1
        c+=1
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
      console.log("about to check");
      flipR(tile, mark, tiles);
      console.log(tiles.length);
      flipL(tile, mark, tiles);
      console.log(tiles.length);
      flipD(tile, mark, tiles);
      console.log(tiles.length);
      flipU(tile, mark, tiles);
      console.log(tiles.length);
      flipRD(tile,mark,tiles);
      console.log(tiles.length)
      if (tile.cell.innerText === "" && tiles.length > 0) {
        console.log(tiles);
        flipTiles(tiles, mark);
        setMark(tile, mark);
        turn++;
      }
    };
  }
}

setMark(othello[3][3], "⚪️");
setMark(othello[3][4], "⚫️");
setMark(othello[4][3], "⚫️");
setMark(othello[4][4], "⚪️");
