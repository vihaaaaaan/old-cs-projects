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
