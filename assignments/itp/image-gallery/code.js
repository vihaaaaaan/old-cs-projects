/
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

/*const lineOfCircles = (radius) =>{
  const numCircles = Math.floor(width/(radius*2));
  const extraSpace = width-numCircles*radius*2;
  for (let i = 0; i < numCircles; i++) {
    drawFilledCircle(extraSpace/2+radius+i*radius*2, height/2, radius, 'red')
  }
};

lineOfCircles(50);

const lineOfCirclesAlt = (r) => {
  const numCircles = Math.floor(width / (r * 2));
  const extraSpace = width - numCircles * r * 2;
  for (let i = 0; i < numCircles; i++) {
    if (i % 2 === 0)  {
    drawFilledCircle(extraSpace / 2 + r + i * r * 2, height / 2, r, "blue");

    }else{
    drawFilledCircle(extraSpace / 2 + r + i * r * 2, height / 2, r, "red");

    }
  
  }
};

lineOfCirclesAlt(50);

const circlenf = (r, t, c) => {
  drawCircle(width / 2, height / 2, r, c, t);
};

const concentricCircles = (t) => {
  let a = height / 2;
  let inc = 1;

  while (a > inc) {
    circlenf(inc, t, "blue");
    console.log((inc = inc + t));
    circlenf(inc, t, "red");
    console.log((inc = inc + t));
  }
};
concentricCircles(1);*/

const 
