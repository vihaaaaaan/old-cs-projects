/*
 * This code is running in an environment the same as simple-draw. Thus you have
 * two variables that will be helpful.
 *
 *  width - the width of the drawing area.
 *  height - the height of the drawing area.
 *
 * And these methods which do the same thing as in simple-draw.
 *
 *  drawLine(x1, y1, x2, y2, color, lineWidth)
 *
 *  drawCircle(x, y, radius, color, lineWidth=1)
 *
 *  drawRect(x, y, w, h, color, lineWidth=1)
 *
 *  drawTriangle(x1, y1, x2, y2, x3, y3, color, lineWidth=1)
 *
 *  drawFilledCircle(x, y, r, color)
 *
 *  drawFilledRect(x, y, width, height, color)
 *
 *  drawFilledTriangle(x1, y1, x2, y2, x3, y3, color)
 *
 *  clear()
 */

// Some colors you can use. You can also make your own with different strings of
// the form "#xxxxxx" where each x is a digt from 0-9 or a letter from a-f. The
// first two characters represent the red value, the next two the green value,
// and the last two the blue. You can also add another two characters to make
// partially transparent colors. Experiment and see how it works.

// Note that these are variables so when you use them you just use the name with
// no quotation marks. E.g. pumpkin not "pumpkin".

const pumpkin = "#ff7617";
const orange = "#ffa500";
const tangerine = "#ffa800";
const amber = "#ffbf00";
const darkOrange = "#c76e00";
const burntOrange = "#be5103";
const yellowOrange = "#ffb800";
const redOrange = "#ff4b33";
const neonOrange = "#ff5c00";

const skippdyPumpkin = (x, y, r) => {
  const brown = "#5e4118";
  drawFilledCircle(x - r / 4, y, r, pumpkin);
  drawFilledCircle(x + r / 4, y, r, pumpkin);
  drawFilledRect(x - r / 15, y - r - r / 4.5, r / 6, r / 3.5, brown);
  drawFilledTriangle(
    x - r / 7 - 10,
    y - r / 7,
    x - r / 2 - 30,
    y - r / 4,
    x - r / 2 - 30,
    y - r / 2 - 10,
    darkOrange,
  );
  drawTriangle(
    x - r / 7 - 10,
    y - r / 7,
    x - r / 2 - 30,
    y - r / 4,
    x - r / 2 - 30,
    y - r / 2 - 10,
    "black",
    4,
  );
  drawFilledTriangle(
    x + r / 7 + 10,
    y - r / 7,
    x + r / 2 + 30,
    y - r / 4,
    x + r / 2 + 30,
    y - r / 2 - 10,
    darkOrange,
    drawFilledCircle(x, y + r / 4, 30, darkOrange),
  );
  drawTriangle(
    x + r / 7 + 10,
    y - r / 7,
    x + r / 2 + 30,
    y - r / 4,
    x + r / 2 + 30,
    y - r / 2 - 10,
    "black",
    4,
    drawFilledCircle(x, y + r / 4, 30, darkOrange),
      drawCircle(x, y + r / 4, 30, "black",4),
  );
};
skippdyPumpkin(width / 2, height / 2, 120);
