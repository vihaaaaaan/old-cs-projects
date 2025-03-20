// This area is the editor where you can write code that will be saved each time
// you press the blue arrow above. This text you are reading right now is a
// "comment" which is text meant for readers of the code, not for the computer.
// In Javascript, anything after two slashes is treated as a comment.


const mystery = (things) => {
  const stuff = [];
  for (let r = 0; r < things.length; r++) {
    stuff.push(things[r][r]);
  }
  return stuff;
}