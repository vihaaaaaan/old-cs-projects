const examsLeft = (x,y) => {
  return x-y
}
const pencilsNeeded = (x,y) => {
  return x*y
}
const percentage = (x,y) => {
  return x/y
}
const milesPerHour = (x,y) => {
  return x*60/y
}
const bacteria = (x,y) => {
  if (y<13){
    return x
  }else if (13>=y>26){
    return x*2
  }else{
  return (x*(Math.floor(y/13)**2))
  }
}
const isEven = (x) => {
  return x%2===0
}
const futureHour24 = (x,y) => {
  return Math.abs((x+y)-24)
}