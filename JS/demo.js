// alert("Hello main.js");

// Console [https://developer.mozilla.org/en-US/docs/Web/API/console]
// console.log("Hello World!");
// console.error("This is an error");
// console.warning("This is a warning");

// Variables
// 1. var = globally scoped (least used)
var age1 = 31;
age1 = 1.17;
console.log(age1);

// 2. let = you can reassign value
let age2 = 31;
age2 = 2.17;
console.log(age2);
let age22;
age22 = 2.543;
console.log(age22);

// 3. const = constant, it can't be changed (always use const unless you know that you're gonna ressign the value)
const age3 = 31;
// age3 = 17; //can't do this
console.log(age3);
// const age32; // Error (can't just declare, you also need to assign the value)

// Data Types
// String, Numbers, Boolean, Null, Undefined, Symbol
const xyz = "hello";
const num = 45;
const rating = 18.7;
const isCool = false;
const x = null;
const y = undefined;
let z;

console.log(typeof x); // object

// Concatenation
console.log("My name is " + xyz + " = " + isCool);
console.log(`My name is ${xyz} = ${isCool}`);
const str1 = `My name is ${xyz} = ${isCool}`;
console.log(str1);
const s = "Hello World";
console.log(s.length);
console.log(s.toLowerCase());
console.log(s.substring(0, 5).toUpperCase());
console.log(s.split(""));

// Arrays = variables that hold multiple values
const arr1 = new Array(1, 2, 3, 4, 5);
console.log(arr1);
const fruits = ["apple", "oranges", "grapes"];
console.log(fruits[1]);
fruits[3] = "banana";
console.log(fruits[3]);
fruits.pop();
fruits.push("Mango");
fruits.unshift("pears");
console.log(fruits);
console.log(Array.isArray("fruits"));
console.log(fruits.indexOf("oranges"));

// Object Literals = key-value pair
const person = {
  firstN: "Rishit",
  lastN: "Makadia",
  age: 20,
  hobbies: ["movies", "sports", "sleeping"],
  address: {
    street: "4th cross road",
    city: "BLR",
    state: "Gujarat",
  },
};
person.email = "rishit@yahoo.in";
console.log(person);
console.log(person.lastN, person.firstN);
console.log(person.hobbies[1]);
console.log(person.address.city);

const {
  firstN,
  lastN,
  address: { state },
} = person;
console.log(state);

// Arrays of object
const todos = [
  {
    id: 1,
    text: "Take out trash",
    isCompleted: true,
  },
  {
    id: 3,
    text: "Go to college",
    isCompleted: false,
  },
  {
    id: 5,
    text: "Watch TV",
    isCompleted: true,
  },
];
console.log(todos[2]);

// json is a data format, using api when you're sending data to the server and receive too in json format
// same as after todos = but with double quotes around everything
// const todoJSON = JSON.stringify(todos);
// console.log(todoJSON);

// Loops
// for (let i = 0; i < todos.length && i<3; i++){
//     console.log(`For Loop Number = ${i}`);
//     console.log(todos[i].text);
// }
// for (let random of todos) {
//     console.log(random.text);
// }

// let i = 0;
// while (i < 3) {
//     console.log(`While Loop Number = ${i}`);
//     i++;
// }

// High order array methods

// Just loops through them
// todos.forEach((todo) => console.log(todo));
// todos.forEach(function (todo) {
//     console.log(todo.id);
// });

//new array from an array
// const todoText = todos.map(function (todo) {
//     return todo.text;
// });
// console.log(todoText);

//new array based on the conditions
// const todoFilter = todos.filter(function (todo) {
//     return todo.isCompleted === true;  // also compares the data type along with value
// }).map(function (todo) {
//     return todo.text;
// });
// console.log(todoFilter);

// Conditionals
// const a = '1';
// if (a == 10 ) {
//     console.log(`Value is correct`);
// }
// else if (a < 10 && x==null) {
//     console.log('Less than 10');
// }
// else {
//     console.log('Greater than 10');
// }

// Ternary Operator
// const b = 18;
// const color = b > 10 ? 'Red' : 'Green';
// console.log(color);

// switch (color) {
//     case 'Red':
//         console.log("STOP");
//         break;
//     case 'Green':
//         console.log("GO Ahead");
//         break;
//     default:
//         console.log("No match found for color");
//         break;
// }

// Functions
// function addNums(num1=1, num2=1) {
//     console.log(num1+num2);
// }
// addNums();
// addNums(2, 3); // Override

// const addNumsSmartly = num1 => num1 + 5;
// const addNums = (num1=1, num2=1) => num1 + num2;
// const addNums = (num1=1, num2=1) => {
//     return num1 + num2;
// }
// console.log(addNums()); // for return

// Object Oriented Programming
// function Person1(firstName, lastName, dob) {
//   this.firstName = firstName;
//   this.lastName = lastName;
//   this.dob = new Date(dob);
//   this.getFullName = function () {
//     console.log(firstName + " " + lastName);
//   };
// }
// Person1.prototype.getBirthYear = function () {
//   return this.dob.getFullYear();
// };

// const p1 = new Person1("Jay", "Ghetia", "10-06-2001");
// console.log(p1);
// // Look at __proto__ in console (function in prototype)
// console.log(p1.dob);
// console.log(p1.dob.getFullYear());
// console.log(p1.getBirthYear());
// console.log(p1.getFullName());


// class Person2 {
//     constructor(firstName, lastName, dob) {
//         this.firstName = firstName;
//         this.lastName = lastName;
//         this.dob =  new Date(dob);
//     }
//     getBirthYear() {
//         return this.dob.getFullYear();
//     }
//     getFullName() {
//         return `${this.firstName} ${this.lastName}`;
//     }
// }
// const p2 = new Person2("Rishit", "Makadia", "05-05-2004")
// console.log(p2);
// console.log(p2.dob);
// console.log(p2.getBirthYear());
// console.log(p2.getFullName());


// top-level 
console.log(window); 
// window.alert(1);


// DOM = Document Object Model

// Single Element Selector
// console.log(document.getElementById('my-form'));
// const myForm = document.getElementById('my-form');
// console.log(myForm);
// console.log(document.querySelector('.container'));

// Multiple Element Selector
// console.log(document.querySelectorAll(".item")); // (new method) can use 
// console.log(document.getElementsByClassName('item')); // Mannually convert to array (old method)
// console.log(document.getElementsByTagName('li')); 

// const items = document.querySelectorAll(".item");
// items.forEach((item) => console.log(item));


// const ul = document.querySelector('.items');
// // ul.remove();
// // ul.lastElementChild.remove();
// ul.firstElementChild.textContent = "Hello";
// ul.children[1].innerText = "Good";
// ul.lastElementChild.innerHTML = '<h3>Just Do It</h3>';

// const btn = document.querySelector('.btn');
// btn.style.background = 'red';
// btn.addEventListener('click', (e) => {
//     e.preventDefault();
//     console.log(e.target);
//     console.log(e.target.className);
//     console.log('click');
//     document.querySelector('#my-form').style.background = 'green';
//     // document.querySelector('body').classList.add('bg-dark');
//     document.querySelector(".items").lastElementChild.innerHTML = '<h6>Ohh</h6>';
// });


const myform = document.querySelector('#my-form');
const nameInput = document.querySelector('#name');
const emailInput = document.querySelector('#email');
const msg = document.querySelector('.msg');
const userList = document.querySelector('#users');

myform.addEventListener('submit', onSubmit);
function onSubmit(e) {
    e.preventDefault();
    // console.log(nameInput.value);
    if (nameInput.value === '' || emailInput.value === '') {
        // alert("Please enter both fields");
        msg.classList.add('error');
        msg.innerHTML = 'Please Enter all fields';
        setTimeout(() => msg.remove(), 3000);
    }
    else{
        // console.log("Success");
        const li = document.createElement('li');
        li.appendChild(document.createTextNode(`${nameInput.value} : ${emailInput.value}`));
        userList.appendChild(li);
        nameInput.value = '';
        emailInput.value = '';
    }
}