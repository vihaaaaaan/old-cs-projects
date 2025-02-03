// Generate a random integer in the range 0-255
const random256 = () => {
  return Math.floor(Math.random() * 256);
}

// An array of three random color values. We'll actually talk about arrays in a
// few weeks.
const randomRGB = () => {
  return [ random256(), random256(), random256() ];
}

// A function to generate a random RGB color value in one of the forms CSS
// understands.
const rgb = (r, g, b) => `rgb(${r}, ${g}, ${b})`;

// A function we can call on any DOM element to set its color to a random value.
const setRandomColor = (element) => {
  // This is a trick for unpacking the three values returned by randomRGB
  const [r, g, b] = randomRGB();

  // Set the background color to the random values by directly setting what is
  // called the "inline" style on the element. In HTML you can do this like:
  // <span style="background: rgb(255, 0, 0);"> though in general actual styles
  // shoud be applied via CSS rules in a .css file.
  element.style.background = rgb(r, g, b);

  // Set the text color to the inverse color so it will be visible.
  element.style.color = rgb(255 - r, 255 - g, 255 - b);
};

// Get a reference to the element with id="grid"
const grid = document.querySelector('#grid');

// Since the grid is styled with five columns, running a loop 5 * 5 times and
// adding an element each time through the loop will give us a 5x5 grid.
for (let i = 0; i < 5 * 5; i++) {

  // Make a new element from scratch.
  const div = document.createElement('div');

  // This is equivalent to writing class="box" in HTML
  div.classList.add('box');

  // Use our setRandomColor function to style the new div
  setRandomColor(div);

  // Register a click handler that will call setRandomColor with the element the
  // handler is installed on as its argument.
  div.onclick = (e) => setRandomColor(e.currentTarget);

  // Finally, we add the div we've made and set up to the grid element.
  grid.append(div);
}

// Set up a click handler for the first (and only) button on the page
document.querySelector('button').onclick = (e) => {

  // Loop through all the divs in the grid
  for (const div of grid.querySelectorAll('div')) {
    // And set each div to a new random color
    setRandomColor(div);
  }
};
