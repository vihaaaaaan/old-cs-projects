const doubleString = (s) => {
  let result = "";
  for (let i = 0; i < s.length; i++) {
    result += s.slice(i, i + 1) + s.slice(i, i + 1);
  }
  return result;
};

const indexOfCharacter = (x1, x2) => {
  for (let i = 0; i < x1.length; i++) {
    if (x1[i] === x2) {
      return i;
    }
  }
  return -1;
};

const isPrime = (s) => {
  if (s <= 1) return false;
  for (let i = 2; i <= Math.sqrt(s); i++) {
    if (s % i === 0) {
      return false;
    }
  }
  return true;
};
