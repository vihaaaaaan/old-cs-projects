const slapstickComedian = (x,y) => {
  return x&&y
}
const emoComedian = (x,y) => {
  return x&&!y
}
const jock = (x,y) => {
  return !x&&y
}
const oneOrTheOther = (x,y) => {
  return x&&!y||!x&&y
}
const goodAtSomething = (x,y) => {
  return x||y
}
const notGoodAtEither = (x,y) => {
  return !x&&!y
}
const bothOrNeither = (x,y) => {
  return x&&y||!x&&!y
}
const amusingOrAtLeastClumsy = (x,y) => {
  return x&&!y||x&&y||!x&&!y
}
const sportyOrSerious = (x,y) => {
  return !x||y
}
const missingSomething = (x,y) => {
  return !(x&&y)
}