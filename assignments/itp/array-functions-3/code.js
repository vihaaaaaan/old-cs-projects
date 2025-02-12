const swap = (a,y,z) => {
  a[y]=a[z]
  a[z]=a[y]
  return a
}