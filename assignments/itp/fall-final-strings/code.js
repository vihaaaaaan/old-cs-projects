const isEmpty = (s) => {
  return s===""
}
const nameOfCity = () => {
  return "Berkeley"
}
const shout = (s) => {
  return s.toUpperCase()
}
const whisper = (s) => {
  return s.toLowerCase()
}
const isAtLeastNCharactersLong = (s,n) => {
  return s.length>=n
}
const isPlural = (s) => {
  return s[s.length-1]==="s"
}
const combineToSame = (x,y,z,v) => {
  return (x+y)===(z+v)
}
const email = (x,y,z) => {
  return (x[0]+y+"@"+z).toLowerCase()
}
const at = (x,y,n) => {
  return x[n]===y[0]&&x[n+1]===y[1]
}