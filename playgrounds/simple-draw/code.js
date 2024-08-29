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
  console.log(`X: ${event.x}, Y: ${event.y}`);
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

drawFilledRect(0, 0, 1000, 1000, "lightblue");

drawFilledCircle(width / 2 - 80, height / 1.95, 15, "blue");
drawFilledCircle(width / 2 + 80, height / 1.95, 15, "blue");
drawCircle(width / 2 + 80, height / 1.95, 15, "black", 3.5);
drawCircle(width / 2 - 80, height / 1.95, 15, "black", 3.5);
drawFilledCircle(width / 2, height / 2, 75, "yellow");
drawFilledCircle(width / 2, height / 1.7, 25, "blue");
drawFilledCircle(width / 2, height / 1.9, 35, "yellow");
drawFilledCircle(width / 2.2, height / 2.2, 10, "blue");
drawFilledCircle(width / 1.83, height / 2.2, 10, "blue");
drawCircle(width / 2, height / 2, 78, "black", 7);
drawCircle(width / 2.2, height / 2.2, 12, "white", 3.5);
drawCircle(width / 1.83, height / 2.2, 12, "white", 3.5);
drawFilledRect(width / 2 - 55, height / 2.5, 30, 20, "yellow");
drawTopCircle(width / 2, height / 2.5, 70, "orange");
drawFilledRect(
  width / 2 - 70 - 55,
  height / 2 - 52,
  70 * 2 + 55,
  height / 18,
  "pink",
);
