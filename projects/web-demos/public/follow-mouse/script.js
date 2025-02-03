// The mouse is a div in our original HTML. If you look in style.css You'll see
// there's a rule that sets position: absolute on this element. That means that
// rather than being laid out automatically by the browser it is positioned via
// two other CSS properties, 'left' and 'top'.
const mouse = document.getElementById('mouse');

// Register an event handler that calls whenever the mouse moves.
document.documentElement.onmousemove = (e) => {

  // Apply an inline style to the mouse div, using the x property from the event
  // e to get the current x position of the mouse.
  mouse.style.left = `${e.x}px`;

  // And use the e's y property to get the current y position of the mouse.
  mouse.style.top = `${e.y}px`;
};

// Register a handler for when the mouse is clicked anywhere in the page
document.documentElement.onclick = (e) => {

  // Make a copy of the original mouse div. (The argument true says to make a
  // "deep" clone that includes the contents of the element too, in this case
  // the text of the mouse emoji.)
  const m = mouse.cloneNode(true);

  // Remove the id attribute so when we add it the document it doesn't conflict
  // with the original.
  m.removeAttribute('id');

  // Add the clone to the body where it will stick in place because its top and
  // left style properties are no longer being updated.
  document.querySelector('body').append(m);
};
