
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
}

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
concentricCircles(20);

const line = (a1, b1, a2, b2) => {
  drawLine(a1, b1, a2, b2, "black", 1)
}

const curve = (n) => {
  let a1= 1
  let b1= 1
  let a2= 1
  let b2= height

  while(b1<height) {
    line(a1, b1, a2, b2)
    console.log(b1=b1+n)
    console.log(a2=a2+n)
  }
}

curve(10)

*/
const lineOfCircles = (radius) =>{
  const numCircles = Math.floor(width/(radius*2));
  const extraSpace = width-numCircles*radius*2;
  for (let i = 0; i < numCircles; i++) {
    drawCircle(extraSpace/2+radius+i*radius*2, radius, radius, 'blue')
    drawCircle(extraSpace/2+radius+i*radius*2, (radius*1.5)*2, radius, 'blue')
    drawCircle(extraSpace/2+radius+i*radius*2, radius, radius, 'blue')
    drawCircle(extraSpace/2+radius+i*radius*2, radius, radius, 'blue')
    drawCircle(extraSpace/2+radius+i*radius*2, radius, radius, 'blue')
    drawCircle(extraSpace/2+radius+i*radius*2, radius, radius, 'blue')
  }
};

/*const rowsOfCircles = () =>{
  const numRows = Math.floor(height/(radius*2))
  const extraSpace = height-numCircles*radius*2;
  for (let i = 0; i<numRows; i++) {

  }
}
*/
lineOfCircles(25);
