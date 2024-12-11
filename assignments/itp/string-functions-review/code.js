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
const simplePigLatin=(s,n)=>{
  return s.slice(n,s.length)+s.slice(0,n)+"ay"
}