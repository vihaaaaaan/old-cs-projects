
const setMark = (tile, mark) => {
    tile.mark = mark
    tile.cell.innerText = mark
}

const othelo = []
let turn = 0
const board = document.querySelector("#board");
for (let r = 0; r < 8; r++) {
    othelo.push([])
    for (let c = 0; c < 8; c++) {
        const tile = { cell: document.createElement('div'), mark: "" }
        othelo[r].push(tile)
        board.append(tile.cell);
        tile.cell.onclick = (e) => {
            if (tile.cell.innerText === "") {
                if (turn % 2 === 0) {
                    setMark(tile, "⚪️")
                } else {
                    setMark(tile, "⚫️")
                }
                turn++
            }
            console.log(othelo)

        }
    }
}
setMark(othelo[3][3], "⚪️")
setMark(othelo[3][4], "⚫️")
setMark(othelo[4][3], "⚫️")
setMark(othelo[4][4], "⚪️")

