// Put code here to add event handlers to the three colored divs above so that
// when they are clicked the text in the box above them changes to the name of
// the color that was clicked. For bonus points, set the color of the text to
// match its name.

// Note that all the elements you need to interact with have id attributes set
// so you can get them with querySelector with an id selector.

// For example, the line of code below gets a reference to the node representing
// the message paragraph which you can then use to set its text.
let correctCount = 0
const colors = ['Red', 'Green', 'Blue'];
   
const randomColor = () => {
  return colors[Math.floor(Math.random() * colors.length)];
};
const msg= document.querySelector('#message')
const redButton = document.querySelector('#red');
const clickCounter = (e) => {
  msg.innerText = randomColor()
  msg.style.color= randomColor()
};
clickCounter()
const redClick = () =>{
  if(msg.innerText==="Red"){
    correctCount++
    counter.innerText = correctCount
  }
clickCounter()
}

const greenClick = () =>{
  if(msg.innerText==="Green"){
    correctCount++
    counter.innerText = correctCount
  }
clickCounter()
}

const blueClick = () =>{
  if(msg.innerText==="Blue"){
    correctCount++
    counter.innerText = correctCount
  }
clickCounter()
}
document.querySelector('#red').onclick = clickCounter;
const msg2 = document.querySelector('#message');
const greenButton = document.querySelector('#green');
document.querySelector('#green').onclick = clickCounter;
document.querySelector('#red').onclick = redClick;
document.querySelector('#green').onclick = greenClick;
document.querySelector('#blue').onclick = blueClick;




