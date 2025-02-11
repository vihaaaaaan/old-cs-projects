let count = 0
const countTens = (x) => {
  for (let i=0; i<x.length; i++){
  if (x[i] === 10){
    count++
  }
  }
return count
}