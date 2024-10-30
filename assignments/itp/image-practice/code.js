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

const fiftyYL = () => {
drawLine(width/2,0,width/2,height,"blue",1)
}
//fiftyYL()

const yardLines = () => {
  const space = width/10
  for(let i=0; i<9; i++) {
    drawLine((space*i)+space,0,(space*i)+space,height,"blue",1)
  }

}
//yardLines()

const footballFeild = () => {
  const space=width/14
  for(let i=0; i<11; i++) {
    if(i===0||i===10){
      drawLine((space*i)+space*2,0,(space*i)+space*2,height,"red",1)
    }else{
      drawLine((space*i)+space*2,0,(space*i)+space*2,height,"blue",1)
    }
  }
}
//footballFeild()

const circleInTopLeftCorner = () => {
  const r=30
  drawCircle(r,r,r,"red")
}
//circleInTopLeftCorner()

const circleInToRightCorner = () => {
  const r=30
  drawCircle(width-r,r,r,"red")
}
//circleInToRightCorner()

const circleInBotomLeftCorner = () => {
  const r=30
  drawCircle(r,height-r,r,"red")
}
//circleInBotomLeftCorner()

const circleInBottomRightCorner = () => {
  const r=30
  drawCircle(width-r,height-r,r,"red")
}
//circleInBottomRightCorner()

const centeredCircle = () => {
  const r=30
  drawCircle(width/2,height/2,r,"red")
}
//centeredCircle()

const twoCirclesCentered = () => {
  const r=30
  drawFilledCircle(width/2-r,height/2,r,"blue")
  drawFilledCircle(width/2+r,height/2,r,"red")
}
twoCirclesCentered()