// Lexical scoping -->
// JavaScript follows lexical scoping. This means a variable can be accessed inside its own function and all inner functions, but not outside of them.-->
var a=10 
function fun() { 
    var b=20 
    function fun2() { 
        var c=30 
        console.log(a); 
        console.log(b); 
        console.log(c); 
    } 
        console.log(c); //not accesseble because the variable c is out of the scope --> 
    } console.log(b); // not accesseble because the variable b is out of the scope --> 
    console.log(a); //accessble -->
 