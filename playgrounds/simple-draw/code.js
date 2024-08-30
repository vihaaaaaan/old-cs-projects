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

const face = (x,y, s) => {
drawFilledCircle((x - 80)/15*s, (y-10)/15*s, s, "blue");
drawFilledCircle((x + 80)/15*s, (y-10)/15*s, s, "blue");
drawCircle((x + 80)/15*s, (y-10)/15*s, s, "black", 3.5/15*s);
drawCircle((x - 80)/15*s, (y-10)/15*s, s, "black", 3.5/15*s);
drawFilledCircle(x/15*s, y/15*s, 75/15*s, "yellow");
drawFilledCircle(x/15*s, (y+33)/15*s, 25/15*s, "blue");
drawFilledCircle(x/15*s, (y+10)/15*s, 35/15*s, "yellow");

drawCircle(x/15*s, y/15*s, 78/15*s, "black", 7/15*s);

drawCircle((x+35)/15*s, (y-15)/15*s, 12/15*s, "white", 3.5/15*s);
drawFilledCircle((x+35)/15*s, (y-15)/15*s, 10/15*s, "blue");

drawFilledCircle((x-40)/15*s, (y-15)/15*s, 10/15*s, "blue");
drawCircle((x-40)/15*s, (y-15)/15*s, 12/15*s, "white", 3.5/15*s);
drawFilledRect((x-40 - 12)/15*s, (y-20-15)/15*s, 24/15*s, 20/15*s, "yellow");

drawTopCircle(x/15*s, (y - 52)/15*s, 70/15*s, "orange");
drawFilledRect((x - 70 - 55)/15*s, (y - 52)/15*s, (70 * 2 + 55)/15*s, 20/15*s, "orange");
}



let xposition=100
let yposition=100
let speedx=12
let speedy=3







animate(() => {
  clear();

  yposition= yposition+speedy;
  xposition= xposition+speedx;


  
  face(xposition, yposition, 30)
 


  if(yposition > height-100*2) {
    (speedy=-speedy)
  }
  if(yposition < 100*2) {
    (speedy=-speedy)
  }

  if(xposition > width - 100*2) {
    (speedx=-speedx)
  }

  if(xposition < 100*2) {
    (speedx=-speedx)
  }
  
});