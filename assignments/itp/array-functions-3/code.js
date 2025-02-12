const swap = (a,y,z) => {
  const b = y
  const d = z
  a[b]=a[d]
  a[d]=a[b]
  return a
}