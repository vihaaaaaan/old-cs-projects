const swap = (a,y,z) => {
  const b = y
  a[b]=a[z]
  a[z]=a[b]
  return a
}