const meaningOfLife = () => {
  return 42
}
const theArgument = (s) => {
  return s
}
const firstArgument = (x,y) => {
  return x
}
const secondArgument = (x,y) => {
  return y
}
const sum = (x,y) => {
  return x+y
}
const timesTen = (s) => {
  return s*10
}
const left = (x,y) => {
  return x-y
}
const leftOver = (x,y) => {
  return x%y
}
const fraction = (x,y) => {
  return x/y
}
const nBits = (x) => {
  return 2**x
}
const nthCharacter = (s,x) => {
  return s[x]
}
const nthCharacterFromEnd = (s,x) => {
  return s.slice(s.length-x,s.length-x+1)
}
const fullName = (x,y) => {
  return x+' '+y
}
const firstName = (s) => {
  return s.slice(0, s.indexOf(" "))
}
const lastName = (s) => {
  return s.slice((s.indexOf(" "))+1)
}
const downUp = (s) => {
  return s.toLowerCase()+s.toUpperCase()
}
const goodLineman = (b,s) => {
  return s&&b
}
const goodPublicSpeaker = (b,s) => {
  return b&&!s
}
const entertaining = (b,s) => {
  return b||s
}
const equal = (x,y) => {
  return x===y
}
const notEqual = (x,y) => {
  return x!==y
}
const isEven = (s) => {
  return s%2===0
}
const divisibleBy = (x,y) => {
  return x%y===0
}
const between = (x,y,z) => {
  return x<y&&y<z
}
const evenLength = (s) => {
  return (s.length)%2===0
}
const longerThan = (x,y) => {
  return x.length>y.length
}
const totalLength = (x,y) => {
  return x.length+y.length
}
const nAfterX = (x,y) => {
  return x[(x.indexOf('x'))+y]
}
const distanceFromEnd = (x,y) => {
  return Math.abs(x.length-x.indexOf(y))
}
const distanceBetweenAandB = (s) => {
  return Math.abs(s.indexOf('a')-s.indexOf('b'))
}
const markedTardy = (minsLate,goodMood) => {
  return !goodMood&&minsLate>0||goodMood&&minsLate>5
}
const perfectSquare = (x) => {
  return x**
}