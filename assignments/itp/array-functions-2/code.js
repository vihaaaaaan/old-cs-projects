const countTens = (x) => {
  let count = 0;
  for (let i = 0; i < x.length; i++) {
    if (x[i] === 10) {
      count++;
    }
  }
  return count;
};

const sum = (x) => {
  let count = 0;
  for (let i = 0; i < x.length; i++) {
    count += x[i];
  }
  return count;
};

const evens = (x) => {
  const result = [];
  for (let i = 0; i < x.length; i++)
    if (x[i] % 2 === 0) {
      result.push(x[i]);
    }
  return result;
};

const anyOverOneHundred = (x) => {
  for (let i = 0; i < x.length; i++) {
    if (x[i] > 100) {
      return true;
    }
  }
  return false;
};

const pyramid = (x) => {
  const result = [];
  for (let i = 1; i < x + 1; i++) {
    for (let j = 0; j < i; j++) {
      result.push(i);
    }
  }
  return result;
};
