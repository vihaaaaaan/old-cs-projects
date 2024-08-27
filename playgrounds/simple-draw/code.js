/*
 * This code is running in an environment with five functions defined:
 *
 *  drawLine(x1, y1, x2, y2, color, lineWidth)
 *
 *    Draws a line from x1,y1 to x2,y2 using the give color. The fifth argument,
 *    lineWidth, is optional and defaults to 1.
 *
 *  drawCircle(x, y, r, color, lineWidth=1)
 *
 *    Draws a circle centered at x,y with radius r using the given color. The
 *    fith argument, lineWidth, is optional and defaults to 1.
 *
 *  drawRect(x, y, width, height, color, lineWidth=1)
 *
 *    Draws a rectangle starting at x,y with the given width, height, and color.
 *    Positive widths go to the right and negative to the left; positive heights
 *    go down and negative heights go up. The sixth argument, lineWidth, is
 *    optional and defaults to 1.
 *
 *  drawFilledRect(x, y, width, height, color)
 *
 *    Draws a filled rectangle starting at x,y with the given width, height, and
 *    color. Positive widths go to the right and negative to the left; positive
 *    heights go down and negative heights go up.
 *
 *  drawFilledCircle(x, y, r, color)
 *
 *    Draws a filled circle centered at x,y with radius r using the given color.
 *
 * There are also a couple variables that might be useful:
 *
 *  width - the width of the drawing area.
 *  height - the height of the drawing area.
 *
 */

document.addEventListener("click", (event) => {
  console.log(`X: ${event.x}, Y: ${event.y}`)
});

const drawHalfCircle = (x, y, r, color) => {
  ctx.fillStyle = color;
  ctx.beginPath();
  ctx.ellipse(x, y, r, r, 0, 0, Math.PI);
  ctx.fill();
};

const drawTopCircle = (x, y, r, color) => {
  ctx.fillStyle = color;
  ctx.beginPath();
  ctx.ellipse(x, y, r, r, 0, Math.PI, 2 * Math.PI);
  ctx.fill();
};

//drawLine(100, 50, 100, 200, 'red');

//drawRect(50, 50, 60, 40, 'black');

let x = width/2;
let y = height/2;


let hatX = width/2;
let hatY = height/2;


drawFilledRect(0, 0, 1000, 1000, 'lightblue');

drawFilledCircle(width/2, height/2, 75, 'yellow');
drawFilledCircle(width/2, height/1.7, 25, 'blue');
drawFilledCircle(width/2, height/1.9, 35, 'yellow');
drawFilledCircle(width/2.2, height/2.2, 10, 'blue');
drawFilledCircle(width/1.83, height/2.2, 10, 'blue');
drawCircle(width/2, height/2, 78, 'black', 7);
drawCircle(width/2.2, height/2.2, 12, 'white', 3.5);
drawCircle(width/1.83, height/2.2, 12, 'white', 3.5);
drawFilledRect(395, 175, 30, 20, 'yellow');
drawTopCircle(width/2, height/2.5, 70, 'orange');
drawFilledRect(350, 153, 160, 20, 'orange');
drawFilledCircle(width - 420, height - 200, 10, 'white');
drawCircle(width - 420, height - 200, 10, 'black',3.25);
drawFilledCircle(width - 480, height - 200, 10, 'white')
drawCircle(width - 480, height - 200, 10, 'black', 3.25)
drawFilledCircle(width - 450, height - 150, 20, 'white')
drawCircle(width - 450, height - 150, 20, 'black',3.25)
drawFilledRect(410, height - 176, 90, 25, 'orange');
drawFilledRect(410, height - 225, 100, 25, 'orange');
drawFilledCircle(450, height - 27, 70, 50, 'orange');
drawCircle(450, height - 27, 70,  'black', 10);
drawFilledRect(322, height - 90, 70, 90, 'LightBlue');
drawFilledRect(510, height - 90, 70, 90, 'LightBlue');
drawLine(395, 292, 398, 400, 'black', 10);
drawLine(505, 292, 505, 363, 'black', 10);
drawLine(427, 313, 424, 361, 'black', 5);
drawLine(475, 314, 478, 361, 'black', 5);