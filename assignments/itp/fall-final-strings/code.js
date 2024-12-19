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