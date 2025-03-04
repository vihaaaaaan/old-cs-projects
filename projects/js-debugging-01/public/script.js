// Fix this code based on the instructions in the page itself.

let clicks = 0;
let thirdFixed = false;

document.querySelector('#first').innerText = "Fixed";


const clickHandler = (e) => {
  document.querySelector('#second').innerText = "Fixed";
  
}
document.querySelector('#second').onclick = clickHandler;


document.querySelector('#third').onclick = (e) => {
  if (thirdFixed) {
    e.currentTarget.innerText = "Fixed";
  } else {
    e.currentTarget.innerText = "Fourth not fixed yet.";
  }
};



document.querySelector('#fourth').onclick = (e) => {
  if (clicks === 2) {
    e.currentTarget.innerText = "Fixed";
    thirdFixed = true;
  }
  clicks++
};
