// var obj={
//     name:"ganesh",
//     age:19
// }
// console.log(obj.age);

// function fun(n){
//     return n+10;
// }
// var result=fun(90);
// console.log(result);

// let a= Number(prompt("enter the marks")); // this prompt will work in browser environment
// if(a>80){
//     console.log("A grade with"+a);
// }
// else if(a>70){
//     console.log("B grade with"+a);
// }
// else{
//     console.log("C grade with"+a);
// }

// var i=0; 
// for(i=0;i<5;i++)
// {
//     i=i+1;
// console.log(i);
// }


// ES-5 Features

// Array Features
// isArray(),  map(), filter(), foreach(), every(), some(), reduce(), indexOf(), lastIndexOf()

// isArray()

// var ar=['nani','sai','thanu']
// var n=10;
// console.log(Array.isArray(ar));

// map()
// var num=[1,2,3,4,5];
// var a=num.map(
//     function(value)
//     {
// //         return value+1;
//             console.log(value);
//      }
//  )
// console.log(a);

// filter
// var num=[3,4,5,6]
// var c=num.filter(
//     function (val)
//     {
//         console.log(val)
//     }
// )

// Indexof

// var number=[1,2,3,4,5,3,6]
// // console.log(number.indexOf(3));
// // LastIndexof
// console.log(number.lastIndexOf(3));


// Stringfy feature

// var data={
//     name:"ganesh",
//     age:19,
//     village:"chendurthi"
// }

// var json=JSON.stringify(data);
// console.log(json);


// Date

// var date=new Date();
// console.log(date.valueOf());


// ES-6 Features
// let , const , template literals , default parameters , arrow functions , spread operator , destructuring , classes , modules

// let and const

// {
//     let a=20 // not accessible outside the block
//     var b=30
// }
// console.log(b);
// console.log(a); // error

// const a=10;
// function fun(){
//     a=a+10; // getting error because we cant change the value of const
//     return a;
// }
// var result=fun();
// console.log(result);

// Arrow Functions

// syntax: varible_type function_name=(parameters)=>{function_body}  // multple arguments
// syntax: varible_type function_name=parameter=>{function_body}  // single argument

// var fun=()=>console.log("hello world");
// fun();

// var funsingle=a=>console.log(a);
// funsingle(30);
// funsingle("Jai Balayya");

// var funmultiple=(a,b)=>{return a*b};
// var resultfun=funmultiple(2,7);
// console.log(resultfun);

// // Classes

// class User{
//     manishi(){
//         console.log("I am a Manishi");  
//     }
//     constructor(name, age){
//         this.name=name;
//         this.age=age;
//     }
//     info(){
//         console.log("name:"+this.name);
//         console.log("age:"+this.age);
//     }
// }

// var obj=new User();
// obj.manishi();

// var obj2=new User("Nani",18);
// obj2.info();

// For...of loop

// syntax: for(variable of iterable){code block}

// var arr=[1,2,3,5,6];

// for(const val of arr){
//     console.log(val);
// }

// For...in loop

// syntax: for(variable in object){code block}

// var obj={
//     name:"ganesh",
//     age:19,
//     village:"chendurthi"
// }   
// for(const key in obj){
//     console.log(key+":"+obj[key]);
// }

// Default Parameters

// function fun(a,b=30)
// {
//     console.log(a);
//     console.log(b);
// }
// fun(20,60);
// fun(40);

// Rest Operator

// Syntax: function_name=(...variable_name)=>{code block}

// function rest(a,...b){    // Alway define rest parameter at last
//     console.log(a);
//     console.log(b); // b will be an array of rest of the parameters 

//     this.a=a;
//     this.b =b;
//     var sum=0;
//     for(var i=0;i<this.b.length;i++)
//     {
//         sum=sum+this.b[i];
//     }
//     var total=sum+a;
//     console.log("sum of rest parameters is "+sum);
//     console.log("total sum is "+total);
// } 
// rest(10,20,30,40,50);


// Spread Operator
// Syntax: function_name=(...variable_name)=>{code block}
// it is used to split the array elements

// var arr1=[1,2,3,4,5];
// var arr2=[6,7,8,9,10]
// var arr=[...arr1,...arr2];  // by use of spread operator we can merge two arrays
// console.log(arr); 

// Destructuring
// it is used to unpack values from arrays or properties from objects into distinct variables

// Object Destructuring
// var obj={
//     name:"ganesh",
//     age:19,
//     village:"chendurthi"
// }
// //console.log(name); // we get error beacuase name is in the object

// // by destructuring we can access the properties of object directly

// var {name, village}=obj;
// console.log(name);
// //console.log(age);// we get error because age is not destructured

// console.log(village);

// // Array Destructuring
// var arr=[10,20,30,40,50];
// var [a,b,,d,e]=arr;
// console.log(a);
// // console.log(c); // we get error because c is not destructured
// console.log(e); 

// console.log(typeof null)

// let x = 0;

// if (x) {
//   console.log("True");
// } else {
//   console.log("False");
// }

 console.log(5 == "5", 5 === "5");
 