const makeArray = (x, y, z) => {
  let a = [];
  a.push(x);
  a.push(y);
  a.push(z);
  return a;
};

const firstElement = (a) => {
  return a[0];
};

const lastElement = (a) => {
  return a[a.length - 1];
};

const setFirstElement = (a, x) => {
  a[0] = x;
  return a;
};

const setLastElement = (a, x) => {
  a[a.length - 1] = x;
  return a;
};

const addElement = (a, x) => {
  a.push(x);
  return a;
};

const countTens = (a) => {
  let count = 0;
  for (let i = 0; i < a.length; i++) {
    if (a[i] === 10) {
      count++;
    }
  }
  return count;
};

const sum = (a) => {
  let count = 0;
  for (let i = 0; i < a.length; i++) {
    count += a[i];
  }
  return count;
};

const evens = (a) => {
  let s = [];
  for (let i = 0; i < a.length; i++) {
    if (a[i] % 2 === 0) {
      s.push(a[i]);
    }
  }
  return s;
};

const anyOverOneHundred = (a) => {
  for (let i = 0; i < a.length; i++) {
    if (a[i] > 100) {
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

const swap = (a,x,y) => {
  const b=a[x]
  a[x]=a[y]
  a[y]=b
  return a
}

const fill = (a,x) => {
  for (let i = 0;i<a.length;i++){
    a[i]=x
  }
  return a
}

const totalOddNumbers = (a) => {
  let count =0
  for (let i = 0;i<a.length;i++){
    if(a[i]%2!==0){
      count+=a[i]
    }
  }
  return count
}

const countOddNeighbors = (a) => {
  let count =0
  for (let i = 0;i<a.length-1;i++){
    if(a[i]%2!==0&&a[i+1]%2!==0){
      count++
    }
  }
  return count
}

const firstLetters = (a) => {
  let result=''
  for (let i=0;i<a.length;i++){
result+=a[i].slice(0,1)
  }
  return result
}