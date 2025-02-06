// Put code here to add event handlers to the three colored divs above so that
// when they are clicked the text in the box above them changes to the name of
// the color that was clicked. For bonus points, set the color of the text to
// match its name.

// Note that all the elements you need to interact with have id attributes set
// so you can get them with querySelector with an id selector.

// For example, the line of code below gets a reference to the node representing
// the message paragraph which you can then use to set its text.

const clickCounter = (e) => {
    message.innerText = e.currentTarget.innerText;
    message.style.color = e.currentTarget.id;
}

const message = document.querySelector('#message')

const redButton = document.querySelector('#red');
document.querySelector('#red').onclick = clickCounter;

const greenButton = document.querySelector('#green');
document.querySelector('#green').onclick = clickCounter;

const blueButton = document.querySelector('#blue');
document.querySelector('#blue').onclick = clickCounter;