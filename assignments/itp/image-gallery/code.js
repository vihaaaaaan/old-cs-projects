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

//lineOfCircles(50);

const lineOfCirclesAlt = (r) => {
  const numCircles = Math.floor(width / (r * 2));
  const extraSpace = width - numCircles * r * 2;
  for (let i = 0; i < numCircles; i++) {
    if (i % 2 === 0) {
      drawFilledCircle(extraSpace / 2 + r + i * r * 2, height / 2, r, "blue");
    } else {
      drawFilledCircle(extraSpace / 2 + r + i * r * 2, height / 2, r, "red");
    }
  }
};

//lineOfCirclesAlt(50);

const concentricCircles = (n) => {
  let radius = height / 2;
  let reduce = radius / n;
  for (let i = 0; i < n; i++) {
    if (i % 2 === 0) {
      drawFilledCircle(width / 2, height / 2, radius, "blue");
    } else {
      drawFilledCircle(width / 2, height / 2, radius, "red");
    }
    radius -= reduce;
  }
};

//concentricCircles(10);

const line = (a1, b1, a2, b2) => {
  drawLine(a1, b1, a2, b2, "black", 1);
};

const curve = (n) => {
  let a1 = 1;
  let b1 = 1;
  let a2 = 1;
  let b2 = height;

  while (b1 < height) {
    line(a1, b1, a2, b2);
    console.log((b1 = b1 + n));
    console.log((a2 = a2 + n));
  }
};

//curve(10)

const lineOfCcircles = (radius, row, vExtraSpace) => {
  const d = radius * 2;
  const numCircles = Math.floor(width / (radius * 2));
  const extraSpace = width - numCircles * radius * 2;
  for (let i = 0; i < numCircles; i++) {
    drawCircle(
      extraSpace / 2 + radius + i * radius * 2,
      d * row + radius + vExtraSpace / 2,
      radius,
      "blue",
    );
  }
};
const rowsOfCircles = (radius) => {
  const d = radius * 2;
  const numRows = Math.floor(height / (radius * 2));
  const vExtraSpace = height - numRows * d;
  for (let i = 0; i < numRows; i++) {
    lineOfCcircles(radius, i, vExtraSpace);
  }
};
//rowsOfCircles(20);

const lineOfSquares = (w, row, vExtraSpace) => {
  const numSquare = Math.floor(width / w);
  const extraSpace = width - numSquare * w;
  for (let i = 0; i < 8; i++) {
    if (i % 2 === 0) {
      drawFilledRect(
        extraSpace / 2 + w + i * w,
        w * row + w + vExtraSpace / 2,
        w,
        w,
        "blue",
      );
    } else {
      drawFilledRect(
        extraSpace / 2 + w + i * w,
        w * row + w + vExtraSpace / 2,
        w,
        w,
        "red",
      );
    }
  }
};

const lineOfSquares2 = (w, row, vExtraSpace) => {
  const numSquare = Math.floor(width / w);
  const extraSpace = width - numSquare * w;
  for (let i = 0; i < 8; i++) {
    if (i % 2 === 0) {
      drawFilledRect(
        extraSpace / 2 + w + i * w,
        w * row + w + vExtraSpace / 2,
        w,
        w,
        "red",
      );
    } else {
      drawFilledRect(
        extraSpace / 2 + w + i * w,
        w * row + w + vExtraSpace / 2,
        w,
        w,
        "blue",
      );
    }
  }
};

const rowsOfSquares = (w, numRow, i) => {
  const numRows = Math.floor(height / w);
  const vExtraSpace = height - numRows * w;
  const evenRow = numRow % 2 === 0;
  const evenCol = i % 2 === 0;
  for (let i = 0; i < 8; i++) {
    if (evenRow === evenCol) {
      lineOfSquares(w, i, vExtraSpace);
    } else {
      lineOfSquares2(w, i, vExtraSpace);
    }
  }
};
//rowsOfSquares(35);

const rowsOfsSquares = (w, numRow, i) => {
  const numRows = Math.floor(height / w);
  const numSquare = Math.floor(width / w);
  const extraSpace = width - numSquare * w;
  const vExtraSpace = height - numRows * w;
  const evenRow = numRow % 2 === 0;
  const evenCol = i % 2 === 0;
  for (let i = 0; i < 8; i++) {
    if (evenRow === evenCol) {
      drawFilledRect(
        extraSpace / 2 + w + i * w,
        w * row + w + vExtraSpace / 2,
        w,
        w,
        "blue",
      );
    } else {
      drawFilledRect(
        extraSpace / 2 + w + i * w,
        w * row + w + vExtraSpace / 2,
        w,
        w,
        "red",
      );
    }
  }
};
rowsOfsSquares(35);
