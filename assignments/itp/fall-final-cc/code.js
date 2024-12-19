const isVowel = (s) => {
  return s.length === 1 && "aeiou".indexOf(s) !== -1;
}

const isLetter = (s) => {
  return s.length === 1 && "abcdefghijklmnopqrstuvwxyz" !== -1;
}
const letterGrade = (x) => {
if(x>=0.9){
  return "A"
}else if(0.9>x&&x>=0.8){
  return "B"
}else if(0.8>x&&x>=0.7){
  return "C"
}else if(0.7>x&&x>=0.6){
  return "D"
}else{
  return "F"
}
}
const countVowelNeighbors = (s) => {
let count = 0
for (let i=0;i<s.length;i++){
  if(s[i]===isVowel(s)&&s[i-1]===isVowel(s)){
count++
  }
}
}
return count
}
const longestRun = (s) => {
let count =0
}