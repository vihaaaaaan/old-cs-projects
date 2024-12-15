const doubleString = (s) => {
let result = ''
for (let i=0; i<s.length; i++) {
result +=  s[i]+s[i]
}
return result
}
const indexOfCharacter = (s,n) => {
  for (let i=0; i<s.length;i++){
    if (s[i] === n){
      return i
    } 
    }
    return -1
  }
const isPrime = (x) => {
  for(let i=2; i<Math.sqrt(x);i++) {
    if (((x/i)%10)>=0){
      return true
    }
  }
  return false
}
