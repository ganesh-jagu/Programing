/*
// variables
let a=2
let b="123"
let c= String(a)
let d= Number(b)
let e=Boolean(a)
console.log(a)
console.log(b)
console.log(typeof(a))
console.log(typeof(b))
console.log(typeof(c))
console.log(typeof(d))
console.log(typeof(e))
console.log("log"+d)

//operators
let x="jagu"
let y="ganesh"
let w=" "
let z=x+w+y
console.log(x)
console.log(y)
console.log(z)

//loop

let f=3
const j=++f
console.log(f)
console.log(j)
let a=1
while (a<10)
{
    console.log("number"+a)
    a++
}*/

// for loop
// for(let i=0; i<=5;i++)
// {
// console.log(i);
// }

// for in loop

// const user={name:"nani",age:19}
// for(const key in user)
// {
//     console.log(key+":"+user[key])
// }

// for of loop

// const colors=["green","red","blue"]
// for(const color of colors)
// {
//     console.log(color)
// }

// while loop

// let i=0
// while(i<5)
// {
//     console.log(i)
//     i++
// }


// do while loop

// let i=0;
// do{
//     console.log(i);
//     i++
// }
// while(i<0)

// Jumping statements

let i=0;
for(i=0;i<=10;i++)
{
    if(i==5)
    {
        break;
    }
    console.log(i);
}
for(let j=20;j<=30;j++){
    if(j==24)
    {
        continue;
    }
    console.log(j)
}
function sum(x,y)
{
    add=x+y;
    return add;
}
add=sum(5,6);
console.log("Addition "+add)
    
/*//Objects without using class

var mobile={
    "company name" :"Redmi",
    model:"Note 4",
    color: "blaack"
}
//  console.log(mobile["company name"])
console.log(mobile)
mobile.model="realmi"
console.log(mobile.model)
Object.freeze(mobile)
mobile.model="android"
console.log(mobile.model)*/

// Object using class

/*class Mobile
{
    constructor(company,model,color)
    {
        this.company=company
        this.model=model
        this.color=color
    }
}
var obj = new Mobile("Redmi","Note 4","black")
console.log(obj)
console.log(obj.company)*/

