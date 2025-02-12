const swap = (a,y,z) => {
  const b = y
  a[y]=a[z]
  a[z]=a[b]
  return a
}