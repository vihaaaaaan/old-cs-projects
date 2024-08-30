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

const face = (x,y) => {
drawFilledCircle(x - 80, y-10, 15, "blue");
drawFilledCircle(x + 80, y-10, 15, "blue");
drawCircle(x + 80, y-10, 15, "black", 3.5);
drawCircle(x - 80, y-10, 15, "black", 3.5);
drawFilledCircle(x, y, 75, "yellow");
drawFilledCircle(x, y+33, 25, "blue");
drawFilledCircle(x, y+10, 35, "yellow");

drawCircle(x, y, 78, "black", 7);

drawCircle(x+35, y-15, 12, "white", 3.5);
drawFilledCircle(x+35, y-15, 10, "blue");

drawFilledCircle(x-40, y-15, 10, "blue");
drawCircle(x-40, y-15, 12, "white", 3.5);
drawFilledRect(x-40 - 12, y-20-15, 24, 20, "yellow");

drawTopCircle(x, y - 52, 70, "orange");
drawFilledRect(x - 70 - 55, y - 52, 70 * 2 + 55, 20, "orange");
}

face(200, 200)

let xposition=100
let yposition=100
let speedx=10
let speedy=10

/*animate() => {
  clear();












}


*/






animate((t) => {
  clear();

  yposition= yposition+speedy;
  xposition= xposition+speedx;

 // if(yspeed<1) {
   // yspeed = yspeed -1
 // }

  drawFilledCircle((xposition), (yposition), 70, 'brown');
  drawCircle((xposition), (yposition), 70, 'black', 4);
  
  face(xposition, yposition)
 
 //if(xpos = width) {
 // (xspeed=-yspeed)

  if(yposition > height-100) {
    (speedy=-speedy)
  }
  if(yposition < 100) {
    (speedy=-speedy)
  }

  if(xposition > width - 100) {
    (speedx=-speedx)
  }

  if(xposition < 100) {
    (speedx=-speedx)
  }
  
});