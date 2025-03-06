// Write your code here.

const connect = [
    ['', '', '', '', '', '', ''],
    ['', '', '', '', '', '', ''],
    ['', '', '', '', '', '', ''],
    ['', '', '', '', '', '', ''],
    ['', '', '', '', '', '', ''],
    ['', '', '', '', '', '', ''],
];
console.log(connect)

const colors = ['Red', 'Green', 'Blue'];
const randomColor = () => {
  return colors[Math.floor(Math.random() * colors.length)];
};

const board = document.querySelector("#board");
for (let i = 0; i < 42; i++) {
    const cell = document.createElement('div');
    board.append(cell);
    cell.style.color = randomColor()
}
