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
  if (x<=13){
    return x
  }else{
  return (x*(Math.floor(y/13)**2))
  }
}