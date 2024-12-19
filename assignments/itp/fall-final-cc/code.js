const isVowel = (c) => {
  return c.length === 1 && "aeiou".indexOf(c) !== -1;
};

const isLetter = (s) => {
  return s.length === 1 && "abcdefghijklmnopqrstuvwxyz" !== -1;
};
const letterGrade = (x) => {
  if (x >= 0.9) {
    return "A";
  } else if (0.9 > x && x >= 0.8) {
    return "B";
  } else if (0.8 > x && x >= 0.7) {
    return "C";
  } else if (0.7 > x && x >= 0.6) {
    return "D";
  } else {
    return "F";
  }
};
const countVowelNeighbors = (s) => {
  let count = 0;
  for (let i = 0; i < s.length; i++) {
    if (i === 0 && isVowel([s[0]])) {
      count += 0;
    } else if (isVowel(s[i]) && isVowel(s[i - 1])) {
      count++;
    }
  }
  return count;
};

const longestRun = (s) => {
  let count = 0;
  for (let i = 0; i < s.length; i++) {
    if (s[i] === s[i - 1]) {
      count++;
    } else {
      count = 0;
    }
  }
  return count;
  //for this function I know that it will only return the last consecutive run it finds but I don't know how to make it find its longest run without it adding different runs together.
};
const numDigits = (x) => {
  return x.length;
  //for this I want to convert x to a string so I can take the length of that string and that will be the write answer.
};
const sumDigits = (x) => {
  let sum = 0;
  while (x !== 0) {
    sum += x % 10;
    x = Math.floor(x / 10);
  }
  return sum;
};
const reverseDigits = (x) => {
  let result = "";
  for (let i = 0; i < x.length; i++) {}
  //for this one I am not sure how to make a new number that doesnt just sum all the digits together but instead puts them in the order I want. My first thought was making a new string out of the old number but first of all the argument is not a string and I need to return a number not a string.
};
const indexOf = (x, y) => {
  for (let i = 0; i < x.length; i++) {
    if (x[i] === y[0] && x[i + 1] === y[1]) {
      return i;
    }
  }
  //I feel like I am pretty close on this one but I just can't figure out how to get it to return -1 when y is not present in x otherwise it is working.
};
const longer = (x,y) => {
  if(x.length>=y.length) {
    return x
  }else{
    return y
  }
}
const whichCameFirst = (s) => {
for (let i=0;i<s.length;i++){
  if (s[i]==="c"&&s[i+1]==="h"){
    return "chicken"
  }else{
    return "egg"
  }
}
}