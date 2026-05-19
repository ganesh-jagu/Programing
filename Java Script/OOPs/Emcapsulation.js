class Person{
    constructor(name, age, salary)
    {
        this.name=name;
        this.age=age;
        this.salary=salary;
    }
    getName(nme)
    {
       let n=nme;
        console.log(n);
    }
    getAge()
    {
        console.log(this.age);
    }
    getSalary()
    {
        console.log(this.salary);
    }
}
const obj=new Person("nani",19,5000);
obj.getName("ganesh");
obj.getAge();
obj.getSalary();