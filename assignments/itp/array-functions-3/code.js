const swap = (a, y, z) => {
  const b = a[y];
  a[y] = a[z];
  a[z] = b;
  return a;
};

const fill = (a, z) => {
  for (let i = 0; i < a.length; i++) {
    a[i] = z;
  }
  return a;
};

const totalOddNumbers = (a) => {
  let count = 0;
  for (let i = 0; i < a.length; i++) {
    if (a[i] % 2 !== 0) {
      count += a[i];
    }
  }
  return count;
};

const countOddNeighbors = (a) => {
  let count = 0;
  for (let i = 0; i < a.length - 1; i++) {
    if (a[i] % 2 !== 0 && a[i + 1] % 2 !== 0) {
      count++;
    }
  }
  return count;
};

const firstLetters = (a) => {
  const result = ''
  for (let i =0;i<a.length;i++){
    let b = a[i].slice(0,1)
    result += b
  }
  return result
}