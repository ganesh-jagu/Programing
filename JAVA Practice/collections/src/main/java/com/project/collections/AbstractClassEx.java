package com.project.collections;

public class AbstractClassEx
{
    public static void main(String[] args) {
        Temp t= new Temp();
        t.sleep();
        t.now();
    }
}
abstract class Demo {

    abstract void now();

    void sleep()
    {
        System.out.println("iam sleeping now");
    }
}
class Temp extends Demo {
void now()
{
    System.out.println("iam still working now");
}

}
