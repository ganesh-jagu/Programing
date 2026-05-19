class parent{
    constructor(age){
this. age=age;
    }

}
class child extends parent
{
    display()
    {
        console.log(this.age);
    }
}
const obj = new child(30);
// const obj2=new parent(30);
obj.display();