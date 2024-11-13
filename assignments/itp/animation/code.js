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

const drawFrame = (t) => {
  const r = ((Math.sin(t / 420) + 1) / 2) * 30;
  const x = ((Math.sin(t / 600) + 1) / 2) * (width - 2 * r) + r;
  const y = ((Math.sin(t / 300) + 1) / 2) * (height - 2 * r) + r;
  //clear();
  drawCircle(x, y, r, "#2a5a8c");
};

//animate(drawFrame);
drawFilledRect(0, 0, width, height, "#D2B48C");
const infinity = () => {
  for (let t = 0; t < 50000; t += 50) {
    const r = ((Math.sin(t / 180) + 1) / 2) * 60;
    const x =((Math.sin(t / 600) + 1) / 2) * 300 + 100;
    const y = ((Math.sin(t / 300) + 1) / 2) * (height - 2 * r) + r;
    //const r1 = ((Math.sin(t/180)+1)/2)*15
    //const x1 = ((Math.sin(t / 600) + 1) / 2) * (width - 2 * r) + r;
    //const y1 = ((Math.sin(t / 300) + 1) / 2) * (height - 2 * r) + r;
    drawCircle(x, y, r, "#2a5a8c");
   // drawCircle(x1, y1, r1,"#2a5a8c");
  }
};

infinity();
