// setTimeout(()=>console.log("massage 1"),5000);
// setTimeout(()=>console.log("Massege 2"),3000);
// setTimeout(()=>console.log("Massege 3"),3000);

// var i=0;
// for(i=0;i<5;i++){
//     console.log("i");
//     setTimeout(()=> console.log(i),1000);
// }
var j=0;
while(j<5){
    let i=j;
    setTimeout(()=> console.log(i),1000*j);
    j=j+1;
}