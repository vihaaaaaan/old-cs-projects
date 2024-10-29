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

const oneCircle = () => {
  drawFilledCircle(width / 2, height / 2, height / 2, "blue");
};
//oneCircle

const vLineOfCircles = (r) => {
  const d = r * 2;
  const numCircles = Math.floor(height / d);
  const extraSpace = width - (numCircles * d);
  for (let i = 0; i < numCircles; i++) {
    drawFilledCircle(extraSpace / 2 + r + i * d, width / 2, r, "red");
  }
};
vLineOfCircles(10);
