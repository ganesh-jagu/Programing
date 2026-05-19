// Abstraction

class ATM{
    constructor(Withdraw){
     this.balance=2000;
        // this.minimum=500;  // declaring globally so it can access throught the program
        this.Withdraw=Withdraw;
    }
    getAmount(){
         this.minimum=1000;// when we declare here only access in this methode.
        if((this.balance-this.Withdraw)>this.minimum){
            console.log("Transaction Successfull")
        }
        else{
            console.log("Transaction Faild");
        }
    }
}
let obj= new ATM(1000);
// obj.minimum=1000;
console.log(obj.minimum);
obj.getAmount();

