// Fix this code based on the instructions in the page itself.

let clicks = 0;
let thirdFixed = false;

document.querySelector('#firs').innerText = "Fixed";

const clickHandler = (e) => {
  document.querySelector('#second').innerText = "Fixed";
}

document.querySelector('#third').onclick = (e) => {
  if (thirdFixed = true) {
    e.currentTarget.innerText = "Fixed";
  } else {
    e.currentTarget.innerText = "Fourth not fixed yet.";
  }
};

document.querySelector('#fourth').onclick = (e) => {
  if (clicks === 3) {
    e.currentTarget.innerText = "Fixed";
    thirdFixed = true;
  }
};
