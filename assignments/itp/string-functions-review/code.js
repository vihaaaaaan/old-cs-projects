const firstCharacter=(s)=>{
  return s[0]
}
const lastCharacter=(s)=>{
  return s.slice(s.length-1,s.length)
}
const everyOther=(s)=>{
  return s[0]+s[2]+s[4]
}
const allButFirst=(s)=>{
  return s.slice(1,s.length)
}
const firstThree=(s)=>{
  return s.slice(0,3)
}
const lastThree=(s)=>{
  return s.slice(s.length-3,s.length)
}
const allButFirstAndLast=(s)=>{
  return s.slice(1,s.length-1)
}
const firstHalf = (s) => {
  return s.slice(0,s.length/2)
}
const secondHalf = (s) => {
  return s.slice(s.length/2)
}
const findFnord = (s) => {
  return s.indexOf('fnord')
}
const stringContains = (s,f) => {
  return !(s.indexOf(f)===-1)
}
const firstAndLast = (s) => {
  return s[0]+s[s.length-1]
}
const swapFrontAndBack = (s) => {
  return s.slice(s.length/2)+s.slice(0,s.length/2)
}
const simplePigLatin=(s,n)=>{
  return s.slice(n,s.length)+s.slice(0,n)+"ay"
}