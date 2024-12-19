const isVowel = (c) => {
  return c.length === 1 && "aeiou".indexOf(c) !== -1;
}

const isLetter = (c) => {
  return c.length === 1 && "abcdefghijklmnopqrstuvwxyz" !== -1;
}
