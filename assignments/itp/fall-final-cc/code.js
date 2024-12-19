const isVowel = (c) => {
  return c.length === 1 && "aeiou".indexOf(c) !== -1;
};

const isLetter = (c) => {
  return c.length === 1 && "abcdefghijklmnopqrstuvwxyz" !== -1;
};
const letterGrade = (x) => {
  if (x >= 0.9) {
    return "A";
  }
  else if (x!>= 0.9) {
    return "B";
  }
  if (0.8 > x >= 0.7) {
    return "C";
  }
  if (0.7 > x >= 0.6) {
    return "D";
  } else {
    return "F";
  }
};
