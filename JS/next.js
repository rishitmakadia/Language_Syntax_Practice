const str = "Rishit";
// function reverseStr(str) {
//     return str.split("").reverse().join("");
// }
// console.log(reverseStr(str));

// function palindrome(str) {
//     for (let i = 0; i < (str.length / 2); i++) {
//         if (str[i] != str[str.length - 1 - i]) return false;
//     }
//     return true;
// }
// console.log(palindrome("MADAM"));

// function largestArray(arr) {
//     // let max = 0;
//     // for (let i = 0; i < arr.length; i++){
//     //     if (arr[i] > arr[max])
//     //         max = i;
//     // }
//     // return arr[max];
//     return Math.max(...arr);
// }
let arr = [3, 55, 3, 2, 5];
// arr=arr.slice(2);
// console.log(largestArray(arr));


// //Callback
// // function greet(name, callback) {
// //     callback(`Hello, ${name}!`);
// // }
// // greet('Geek', message => console.log(message));

// //arrow functions
// function obj(name) {

//     this.name = name;
// }
// const ob1 = new obj("Rishit");
// ob1.age = 21;
// console.log(ob1);

// const obj2 = { name: "csa", age: 32 };
// delete obj2.name;
// console.log(obj2);

// console.log([1, 2, 3].reduce((a, b) => a + b));//adds numbers in the array, together using the reduce mehtod

//

function fibonacci(n) {
    if (n < 2) return n;
    return fibonacci(n - 2) + fibonacci(n - 1);
}
console.log(fibonacci(5));


function factorial(n) {
    if (n < 2) return 1;
    return n * factorial(n - 1);
}
console.log(factorial(5));

let power = (a, b) => {
    if (b === 0) return 1;          
    return a * power(a, b - 1);
}
console.log(power(2, 5));

function frequency(arr) {
    const freq = {};
    for (let i = 0; i < arr.length; i++){
        if (freq[arr[i]]) freq[arr[i]] += 1;
        else freq[arr[i]] = 1;
    }
    return freq;
}
console.log(frequency(arr));

function countChar(str, char) {
    console.log(str.split(char));
    return str.split(char).length-1;
}
console.log(countChar(str, 'i'));
console.log();
const arr2 = [43, 22, 52, 5];
console.log(arr.concat(arr2));

function intersection(arr1, arr2) {
    const set1 = new Set(arr2);
    return arr1.filter(value => set1.has(value));
}
console.log(intersection(arr, arr2));
function union(arr1, arr2) {
    // merges two arrays then removes duplicates
    // and returns the output as a new array.
    return [...new Set([...arr1, ...arr2])];
}

console.log(union(arr, arr2));

function containsSubstring(str, sub) {
    return str.indexOf(sub) != -1;
}

function firstRepeat(str) {
    const charCount = {};
    for (let char of str) {
        charCount[char] = (charCount[char] || 0) + 1;

    }
    for (let char of str) {
        if (charCount[char] == 1) return char;
    }
    return null;

}
console.log(firstRepeat(str));

function longestChar(str) {
    const words = str.split(' ');
    let longest = '';
    for (let lon of words) {
        if (lon.length > longest.length) {
            longest = lon;
        }
    }
    return longest;
}
console.log(longestChar("Geek For Geeks"));

function capitalize(str) {
    const words = str.split(' ');
    for (let i = 0; i < words.length;i++) {
        words[i] = words[i].charAt(0).toUpperCase() + words[i].slice(1);
    }
    return words.join(' ');
}
console.log(capitalize("geek f or Geeks"));

function capitalize2(arr) {
    const words = [...arr];
    for (let i = 0; i < words.length;i++) {
        words[i] = words[i].charAt(0).toUpperCase() + words[i].slice(1);
    }
    return [... words];
}
console.log(capitalize2(['g', 'f', 'g']));

function reverseArr(arr) {
    let reverse = [];
    for (let i = arr.length-1; i >=0;i--) {
        reverse.push(arr[i]);
    }
    return reverse;
}
console.log(reverseArr(['g', 'f', 's']));

const lastEle = (arr) => { return arr[arr.length - 1] };
console.log(lastEle(['g', 'f', 's']));

function removeFalsyValues(arr) {
    const answer = []; 
    for (let i = 0; i < arr.length; i++) {
        if (arr[i]) {
            answer[answer.length] = arr[i]; 
        }
    }
    return answer;
}

console.log(removeFalsyValues([0, 5, false, 6, '', 7]));

const obj = { name: 'dfs', age: 34 };
console.log(obj.age);

let ans = arr.map(function (num) {
    return num * 3;
});
console.log(ans);

class Vehicle{
    constructor(name){
        this.name = name;
        this.age = 5;
    }
    printName(){
        console.log(`${this.name} is a Vehicle`);
    }
}
let obj3 = new Vehicle("Car");
obj3.printName();

let jsonData = '{"name": "Geeks"}';
let parsedData = JSON.parse(jsonData);
console.log(parsedData.name);

function maxDifference(arr1, arr2) {
    return Math.max(...arr1) - Math.max(...arr2);
}
console.log(maxDifference(arr, arr2));

function maxDifference1(arr) {
    const num1 = Math.max(...arr);
    const index = arr.indexOf(num1);
    arr.pop(index);
    return num1 - Math.max(...arr);
}
console.log(maxDifference(arr, arr2));

function removeDuplicate(arr) {
    const ans =new Set(arr);
    return [... ans];
}
console.log(removeDuplicate(arr));

function countVowels(str) {
    let count = 0;
    // Include both lowercase and uppercase vowels
    const vowels = 'aeiouAEIOU'; 
    for (let i = 0; i < str.length; i++) {
        if (vowels.includes(str[i])) {
            count++;
        }
    }

    return count;
}
console.log(countVowels("hello geek"));

function uniqueChar(str) {
    const ans = str.split('');
    const set1 = new Set(ans);
    return [...set1].join('');
}
console.log(uniqueChar(str));