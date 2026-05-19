class parent{
    name()
    {
        console.log("Ganesh");
      var age=80;
        console.log(`my age is ${age} i have`);
    }
}
class child extends parent
{
  
   name()
    {
        
        console.log("Nani");
        super.name();
    }
}
const obj = new child()
obj.name();

// class demo{
//     age()
//     {
//         console.log("My Age is null");
//     }
//     age(n)
//     {
//         console.log(`My age is ${n}`);
//     }
//     age(x,y)
//     {
//         console.log(`my ages is ${x},${y}`);
//     }
// }
// const obj = new demo();
// obj.age();
// obj.age(19);
// obj.age(1,2);

/*  this code is wrong. It will not work as you might expect because JavaScript does not support method overloading. 🚫

Unlike some other programming languages, you cannot have multiple methods with the same name in a JavaScript class, even if they have a different number of parameters.

The Reason and The Result
When the JavaScript engine processes your class, the last defined method with a given name overwrites all previous ones. In your example, the age(x,y) method completely replaces the age() and age(n) methods.

If you were to try and use this code, any call to obj.age(), obj.age(10), or obj.age(10, 20) would execute the final age(x,y) method.

out put:
my ages is undefined,undefined
Polymorphism.js:30
my ages is 19,undefined
Polymorphism.js:30
my ages is 1,2  */
