// class sample
// {
//     constructor(n1,n2)
//     {
//         this.n1=n1;
//         this.n2=n2;
//        console.log(n1+n2);
//     }
//     sum(n1,n2)
//     {
//         console.log("sum"+ (this.n1+this.n2));
//     }
// }
// new sample(70,90).sum(8,9);

// Destructuring
// const temp={
//     name:"ganesh",
//     age: 25,
//     mobile: "8125204347"
// }
// const {age,name,mobile}=temp;
// console.log(temp.age);


// Spread operator
// in object
// var ex1={
//     name: "nani",
//     age: 20
// }
// var ex2={
//     mobile:"79770675377730",
//     mail:"nani@gmail.com",
//     ...ex1
// }
// console.log(ex2);

// IN Arrays

// var ar1=["one","two","three"];
// var ar2=["four","five",...ar1];
// console.log(ar2);

// Map

// var arr=[10,20,30,40];
// var temp= arr.map((ref)=>{
//     if(ref>20){
//         for(var i=0;i<ref,i++){
//            return 0;
//         }
//         return i;
//     }
//     else{
//         return ref;
//     }
// });
// console.log(temp);


// Filter

var arr=[1,2,3,40,30,7,60,8,100];
var temp=arr.filter((ref)=>ref>10);
temp.map((ele)=>console.log(ele))
//console.log(temp);