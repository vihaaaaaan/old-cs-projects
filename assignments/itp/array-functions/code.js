const makeArray = (y,z,m) => {
  const xs=[y,z,m]
  return xs
}

const firstElement = (y) => {
  return y[0]
}

const lastElement = (y) => {
  return y[y.length-1]
}

const setFirstElement = (x,y) => {
  return x[0]=y
}

const setLastElement = (x,y) => {
  return x[x.length-1]=y
}

const addElement = (x,y) => {
  return x.push(y)
}