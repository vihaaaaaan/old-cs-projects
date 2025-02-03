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

// Add a click handler on the very root of our document tree. The argument e is
// the "event" which holds a bunch of information about the click. In this case
// we mostly only care that it happened. We will use e.currentTarget to get the
// DOM element we attached the handler to.
document.documentElement.onclick = (e) => {

  // This is a trick for unpacking the three values returned by randomRGB
  const [r, g, b] = randomRGB();

  // Set the background color to the random values by directly setting what is
  // called the "inline" style on the element. In HTML you can do this like:
  // <span style="background: rgb(255, 0, 0);"> though in general actual styles
  // shoud be applied via CSS rules in a .css file.
  e.currentTarget.style.background = rgb(r, g, b);

  // Set the text color to the inverse color so it will be visible.
  e.currentTarget.style.color = rgb(255 - r, 255 - g, 255 - b);
};
