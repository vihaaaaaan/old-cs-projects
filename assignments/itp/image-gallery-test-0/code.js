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

const lineOfCircles = (radius) => {
  const numCircles = Math.floor(width / (radius * 2));
  const extraSpace = width - numCircles * radius * 2;
  for (let i = 0; i < numCircles; i++) {
    drawFilledCircle(
      extraSpace / 2 + radius + i * radius * 2,
      height / 2,
      radius,
      "red",
    );
  }
};

//lineOfCircles(10)

const lineOfCirclesAlt = (r) => {
  const d = r * 2;
  const numCircles = Math.floor(width / (r * 2));
  const extraSpace = width - numCircles * r * 2;
  for (let i = 0; i < numCircles; i++) {
    if (i % 2 === 0) {
      drawFilledCircle(extraSpace / 2 + r + i * d, height / 2, r, "blue");
    } else {
      drawFilledCircle(extraSpace / 2 + r + i * d, height / 2, r, "red");
    }
  }
};

//lineOfCirclesAlt(20)

const concentricCircles = (n) => {
  let radius = height / 2;
  let subtract = radius / n;
  for (let i = 0; i < n; i++) {
    if (i % 2 === 0) {
      drawFilledCircle(width / 2, height / 2, radius, "blue");
    } else {
      drawFilledCircle(width / 2, height / 2, radius, "red");
    }
    radius -= subtract;
  }
};

//concentricCircles(20)

const lineOfCcircles = (radius, row, vExtraSpace) => {
  const d = radius * 2;
  const numCircles = Math.floor(width / d);
  const extraSpace = width - numCircles * d;
  for (let i = 0; i < numCircles; i++) {
    drawCircle(
      extraSpace / 2 + radius + i * d,
      d * row + radius + vExtraSpace / 2,
      radius,
      "blue",
    );
  }
};
const rowsOfCircles = (n) => {
  const d = n * 2;
  const numRows = Math.floor(height / d);
  const vExtraSpace = height - numRows * d;
  for (let i = 0; i < numRows; i++) {
    lineOfCcircles(n, i, vExtraSpace);
  }
};

//rowsOfCircles(20)

const lineOfCircles = (radius) => {
  const numCircles = Math.floor(width / (radius * 2));
  const extraSpace = width - numCircles * radius * 2;
  for (let i = 0; i < numCircles; i++) {
    drawFilledCircle(
      extraSpace / 2 + radius + i * radius * 2,
      height / 2,
      radius,
      "red",
    );
  }
};
lineOfCircles(10)