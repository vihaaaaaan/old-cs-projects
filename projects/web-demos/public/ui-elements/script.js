// Add a div to every fieldset for logging input events. I could easily have
// written these directly in the HTML but why do the work when I can make the
// computer do it for me.
for (const fs of document.querySelectorAll('fieldset')) {
  fs.append(document.createElement('div'));
}

// This function, called with a particular element and some text, finds the
// enclosing fieldset element via .closest('fieldset') and then selects the
// first div in the fieldset and adds a paragraph containing the text.
const record = (element, text) => {

  // Make a brand new paragraph element
  const p = document.createElement('p');

  // Set the text of the paragraph we just made.
  p.innerText = text;

  // Find enclosing fieldset, and from there the first div, and append the p we
  // just made.
  element.closest('fieldset').querySelector('div').append(p);
}

// An event handler that handles all change events. We use e.target to get the
// actual element that changed as opposed to e.currentTarget is the element we
// attach this handler to which in this code will be the #elements div.
const changeHandler = (e) => {
  if (e.target.getAttribute('type') === 'checkbox') {
    // Checkboxes' values don't change but their checked value does.
    record(e.target, `${e.target.value} ${e.target.checked ? '' : 'un'}checked`);
  } else {
    // For all other elements we just log their new value.
    record(e.target, e.target.value);
  }
};

// Install the handler on the div that contains all the UI elements. Events
// "bubble up" from the element where they actually occur (i.e. the actual input
// element that changed) up through parent elements so we can install event
// handlers at a high level to handle events for many elements below.
document.querySelector('#elements').onchange = changeHandler;

// Install a click handler on all the buttons in the page since button elements
// don't generate change events that would be handled by changeHandler.
for (const el of document.querySelectorAll('button')) {
  el.onclick = (e) => record(e.target, 'Clicked!');
}
