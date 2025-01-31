// Your job is to write Javascript code to build up a page that has the same
// structure as the static page defined in index.html. You are not allowed to
// set innerHTML because the point of this exercise is to use the DOM methods.

// You may--and probably should--write your own functions to avoid having to
// duplicate a lot of code.

// You will want to look at the source of index.html to see what elements are
// being used but almost all the text you need is defined in the variables
// below. Your job is just to build the correct structure. Scroll to the bottom
// of this file to write your code that uses these variables.

const q1 = 'Can you tell me why HTML was developed?';

const a1 = `
  HTML (Hypertext Markup Language) was developed to create a standard way to
  create and structure documents on the World Wide Web. It allows developers to
  create structured documents, including headings, paragraphs, images and links,
  that can be displayed in a web browser. It was created to simplify the process
  of creating and sharing documents online, so that anyone can create and view
  web pages with a consistent look and feel.
`;

const q2 = 'What about using HTML for GUIs?';

const a2 = `
  HTML can be used to create user interfaces for web applications, but it is
  primarily designed as a markup language for creating structured documents to
  be displayed in web browsers. While it can be used to create basic user
  interfaces, it is not typically considered a good choice for creating complex,
  interactive user interfaces. Other technologies such as JavaScript and CSS are
  typically used in conjunction with HTML to create more advanced user
  interfaces for web applications. Additionally, there are other technologies
  such as Electron, React Native and NativeScript that allow to create
  cross-platform desktop and mobile apps using web technologies such as HTML,
  CSS, and JavaScript.
`;

const q3 = 'What are some of the main elements of HTML?';

const a3Start = 'Some of the main elements of HTML include:'

const tagName1 = '<html>';
const tagDesc1 = `:
  This is the root element of an HTML document, and it contains all of the other
  elements.`
  ;

const tagName2 = '<head>';
const tagDesc2 = `:
  This element contains information about the document, such as the title of the
  page, which is displayed in the browser's title bar or tab.
`;

const tagName3 = '<body>';
const tagDesc3 = `:
  This element contains the content of the document that is displayed in the
  browser window.
`;

const tagName4 = '<h1> to <h6>';
const tagDesc4 = `:
  These elements are used for headings and subheadings. <h1> is the highest
  level heading, while <h6> is the lowest.
`;

const tagName5 = '<p>';
const tagDesc5 = `: This element is used for paragraphs of text.`;

const tagName6 = '<a>';
const tagDesc6 = `:
  This element is used for hyperlinks, which allow users to navigate between
  pages on the web.
`;

const tagName7 = '<img>';
const tagDesc7 = `: This element is used to embed images in a web page.`;

const tagName8 = '<ul> and <ol>';
const tagDesc8 = `:
  These elements are used for unordered and ordered lists, respectively.
`;

const tagName9 = '<li>';
const tagDesc9 = `: This element is used for list items.`;

const tagName10 = '<div> and <span>';
const tagDesc10 = `:
  These elements are used for grouping and applying styles to elements on a web
  page.
`;

const a3End = `
  These are some of the main elements, but there are many more available, like
  <header>, <nav>, <main>, <footer>, <form>, <input>, <select>, etc.
`;

const q4 = 'Can you find a picture of the inventor of the web?';

const a4 = `
  I'm sorry, I am a text based model and I am not able to find or show images.
  However, I can tell you that the inventor of the World Wide Web (WWW) is Sir
  Tim Berners-Lee. He is a British computer scientist and is considered to be
  the inventor of the World Wide Web. He proposed and developed the first
  successful communication between a Hypertext Transfer Protocol (HTTP) client
  and server via the Internet in 1989. He also created the first web browser,
  called WorldWideWeb, and the first web server, called httpd. He also wrote the
  first version of the HTML language, which provided the structure for web
  pages. He is currently working on a decentralized web project called Solid.
`;

const imgSrc = '/images/tim-berners-lee.jpg';
const imgAlt = 'A young Tim Berner-Lee';

const gptCreditsStart = 'Text from ';
const gptLinkHref = 'https://chatgpt.com/share/678d570a-484c-800e-9963-ea2b5db2d13f';
const gptLinkText = '2023-01-14 conversation';
const gptCredtsEnd = ' with ChatGPT.';

const photoCreditsStart = 'Photo of a young Tim Berners-Lee from ';
const photoCreditsLinkHref = 'https://www.flickr.com/photos/itupictures/16662336315';
const photoCreditsLinkText = 'Flickr';
const photoCreditsEnd = ' no thanks to ChatGPT.';

const licenseLinkHref = 'https://creativecommons.org/licenses/by/2.0/';
const licenseLinkText = 'CC BY 2.0';

// Grab a reference to the body since we're going to be appending to it a lot.
const body = document.body;

// WRITE YOUR CODE HERE. Here are a few sample lines to get you started.

// Create an H1 element to represent the first H1 in the page
const h1 = document.createElement('h1');
h1.append(q1);
body.append(h1);

const p1 = document.createElement('p');
p1.append(a1);
body.append(p1);

const h2 = document.createElement('h1');
h2.append(q2);
body.append(h2);

const p2 = document.createElement('p');
p2.append(a2);
body.append(p2);

const h3 = document.createElement('h1')
h3.append(q3);
body.append(h3);

const p3 = document.createElement('p')
p3.append(a3Start);
body.append(p3);

const code = document.createElement('ol')

const code1 = document.createElement('li')
const code2 = document.createElement('code')
body.append(code)
code.append(code1)
code1.append(code2)
code2.append(tagName1)
code1.append(tagDesc1)

const code3 = document.createElement('li')
const code4 = document.createElement('code')
body.append(code)
code.append(code3)
code3.append(code4)
code4.append(tagName2)
code3.append(tagDesc2)

const code5 = document.createElement('li')
const code6 = document.createElement('code')
body.append(code)
code.append(code5)
code5.append(code6)
code6.append(tagName3)
code5.append(tagDesc3)

const code7 = document.createElement('li')
const code8 = document.createElement('code')
body.append(code)
code.append(code7)
code7.append(code8)
code8.append(tagName4)
code7.append(tagDesc4)

const code9 = document.createElement('li')
const code10 = document.createElement('code')
body.append(code)
code.append(code9)
code9.append(code10)
code10.append(tagName5)
code9.append(tagDesc5)

const code11 = document.createElement('li')
const code12 = document.createElement('code')
body.append(code)
code.append(code11)
code11.append(code12)
code12.append(tagName6)
code11.append(tagDesc6)

const code13 = document.createElement('li')
const code14 = document.createElement('code')
body.append(code)
code.append(code13)
code13.append(code14)
code14.append(tagName7)
code13.append(tagDesc7)

const code15 = document.createElement('li')
const code16 = document.createElement('code')
body.append(code)
code.append(code15)
code15.append(code16)
code16.append(tagName8)
code15.append(tagDesc8)

const code17 = document.createElement('li')
const code18 = document.createElement('code')
body.append(code)
code.append(code17)
code17.append(code18)
code18.append(tagName9)
code17.append(tagDesc9)

const code19 = document.createElement('li')
const code20 = document.createElement('code')
body.append(code)
code.append(code19)
code19.append(code20)
code20.append(tagName10)
code19.append(tagDesc10)

const pen = document.createElement('p');
pen.append(a3End);
body.append(pen);

const bot = document.createElement('h1');
bot.append(q4);
body.append(bot);

const image = document.createElement("img");
image.setAttribute("src", "/images/tim-berners-lee.jpg");
image.setAttribute("alt", "A young Tin Berner-Lee");
body.append(image);

const pen1 = document.createElement('p');
pen1.append(a4);
body.append(pen1);


const d1 = document.createElement("div");
d1.classList.add("credits");

const bob1 = document.createElement("a")
bob1.setAttribute("href", gptLinkHref)
bob1.append(gptLinkText)

const bob = document.createElement("p");
bob.append(gptCreditsStart, bob1, gptCredtsEnd)

const bob3 = document.createElement("a")
bob3.setAttribute("href", photoCreditsLinkHref)
bob3.append(photoCreditsLinkText)

const bob4 = document.createElement("a")
bob4.setAttribute("href", licenseLinkHref)
bob4.append(licenseLinkText)

const bob2 = document.createElement("p")
bob2.append(photoCreditsStart, bob3, photoCreditsEnd, " (", bob4, ").")

d1.append(bob, bob2);

body.append(d1);