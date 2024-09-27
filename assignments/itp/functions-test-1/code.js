const averageOfTwo = (a,b) => {
  return (a+b)/2
}
const distance = (a,b) => {
  return Math.abs(a-b)
}
const firstName = (s) => {
  return s.slice(0, s.indexOf(" "))
}
const lastName = (s) => {
  return s.slice((s.indexOf(" "))+1)
}
const doingWell = (enoughSleep, keepingUp) => {
  return enoughSleep&&keepingUp
}
const pencilsNeeded = (numStudents, pencils) => {
  return numStudents*pencils
}
const percentage = (correctAnswers, numQuestions) => {
  return (correctAnswers/numQuestions)*100
}
const midpoint = (a,b) => {
  return (a+b)/2
}
const testScore = (three, four) => {
  return (3*three)+four
}
const circumference = (r) => {
  return 2*Math.PI*r
}
const late = (sLate) => {
  return !sLate
}
const tardy = (sLate, pass) => {
  return sLate&&!pass
}
const doHomework = (hasHW, schoolNight) => {
  return hasHW&&schoolNight
}
const neither = (t,f) => {
  return !t&&!f
}
const canDoSlapstick = (funny, athletic, dancer) => {
  return funny&&(athletic||dancer)
}
const firstX = (s) => {
  return s.indexOf("x")
}
const afterX = (s) => {
  return s.slice((s.indexOf("x")+1))
}
const xMarksTheSpot = (s) => {
  return s.slice((s.indexOf("x")-1),(s.indexOf("x")+2))
}
const secondX = (s) => {
  return s.indexOf("x")
}
const initials = (s) => {
  return s[0]+"."+s[s.indexOf(" ")+1]+"."
}
const isEven = (a) => {
  return a%2===0
}
const honorRoll = (gpa, hClasses) => {
  return (gpa>3.8)||(gpa>3.5&&hClasses)
}
const longerThan = (s,x) => {
  return s.lenght>x.lenght
}
const enoughSpots = (a,b) => {
  return b<=a
}
const spaceInBag = (b ,numBags) => {
  return b>=(numBags*15)
}