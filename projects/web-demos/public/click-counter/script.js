// Define our counter. This variable will be initialized when the page loads
let counter = 0;

// Select the first P element in the page so we can manipulate it. That is the P
// in the html: <p>Click me!</p>
const p = document.querySelector('p');

// Define a function to be called every time that P is clicked.
p.onclick = (e) => {

  // Increment our counter to keep track of how many times the P has been
  // clicked.
  counter++;

  // On the first click we'll change the HTML of the P element.
  if (counter === 1) {

    // Note that in the new HTML we are including some other elementst with ids
    // specified. This will make it easier for us to manipulate those later.
    // When we set innerHTML the string we assign is parsed as HTML and the
    // appropriate text and elements added to the document as the children of
    // the element whose innerHTML we are setting.
    p.innerHTML = 'I have been clicked <span id="counter"></span> time<span id="s"></span>.';
  }

  // On the second click we need to pluralize "time"
  if (counter === 2) {
    // Select the span with the id 's' and changes its text. We use textContent
    // rather than innerHTML because we're not including any HTML tags.
    p.querySelector('#s').textContent = 's';
  }

  // On all clicks we update the span with the id 'counter' setting it's text to
  // the value of counter. `${counter}` is a way to build a string with a value
  // of a variable in it.
  p.querySelector('#counter').textContent = `${counter}`;
};
