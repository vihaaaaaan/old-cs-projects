const sumOfSquares = (x, y) => {
  return x * x + y * y;
};
const cubicVolume = (x, y, z) => {
  return x * y * z;
};
const isValidPassword = (l, n, s) => {
  return (l > 7 && n && s) || (l > 11 && (s || n));
};
const alternateCase = (s) => {
  let result = "";
  for (let i = 0; i < s.length; i++) {
    if (i % 2 === 0) {
      result += s[i].toUpperCase();
    } else {
      result += s[i].toLowerCase();
    }
  }
  return result;
};
const formatName = (f, m, l) => {
  return l + ", " + f + " " + m[0] + ".";
};
const createInitials = (s) => {
  let result = "";
  result += s[0];
  for (let i = 0; i < s.length; i++) {
    if (s[i] === " ") {
      result += s[i + 1];
    }
  }
  return result;
};
const betweenBrackets = (s) => {
  return s.slice(s.indexOf("[") + 1, s.indexOf("]"));
};
const matchingAB = (s) => {
  let a = 0;
  let b = 0;
  for (let i = 0; i < s.length; i++) {
    if (s[i] === "a") {
      a++;
    } else if (s[i] === "b") {
      b++;
    }
  }
  return a === b;
};
const extraForQuarters = (p) => {
  return p % 25;
};
const matchingBrackets = (s) => {
  let a = 0;
  let b = 0;
  for (let i = 0; i < s.length; i++) {
    if (s[i] === "[") {
      a++;
    } else if (s[i] === "]") {
      b++;
      if (b > a) {
        return false;
      }
    }
  }
  return a === b;
};
const redactEmail = (s) => {
  return "*".repeat(s.indexOf("@")) + s.slice(s.indexOf("@"), s.length);
};
const maskCreditCard = (s) => {
  return "#".repeat(s.length - 4) + s.slice(s.length - 4, s.length);
};
const snakeToKebab = (s) => {
  let result = "";
  for (let i = 0; i < s.length; i++) {
    if (s[i] === "_") {
      result += "-";
    } else {
      result += s[i];
    }
  }
  return result;
};
const camelToSnake = (s) => {
  let result = "";
  for (let i = 0; i < s.length; i++) {
    if (s[i] === s[i].toUpperCase()) {
      result += "_" + s[i].toLowerCase();
    } else {
      result += s[i];
    }
  }
  return result;
};
const repeatString = (s, n) => {
  let result = "";
  for (let i = 0; i < n; i++) {
    result += s;
  }
  return result;
};
const countMatches = (s, n) => {
  let result = 0;
  for (let i = 0; i < s.length; i++) {
    if (n === s.slice(i, n.length + i)) {
      result++;
    }
  }
  return result;
};
const isPalindrome = (s) => {
  for (let i = 0; i < s.length; i++) {
    if (s[i] !== s[s.length - 1 - i]) {
      return false;
    }
  }
  return true;
};
const sumDigits = (x) => {
  let sum = 0;
  while (x !== 0) {
    sum += x % 10;
    x = Math.floor(x / 10);
  }
  return sum;
};
const isDigit = (x) => {
    if (x===" "){
    return false
  }
  return x >= 0 && x <= 9
};

const isValidNumber = (s) => {
  let dot = 0;
  for (let i = 0; i < s.length; i++) {
    if (!isDigit(s[i])) {
      if (s[i] === "-" && i != 0) {
        return false;
      } else if (s[i] === "." && dot >= 1) {
        return false;
      }else if(s[i]!="."&&s[i]!="-"){
        return false
      }
    }
    if (s[i] === ".") {
      dot++;
    }
  }
  return true
};
