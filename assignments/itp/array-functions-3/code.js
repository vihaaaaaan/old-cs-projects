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