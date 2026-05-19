package com.project.collections;

public class methods {
    public static void main(String[] args) {
        int calc= new sum().add(4,5,9);
        System.out.println(calc);
    }
}
class sum
{
    int a;
    int b;
    public int add(int a, int b)
    {
        this.a=a;
        this.b=b;
        int z=a+b;
        return z;
    }
    public int add(int a, int b, int c)
    {
        return a+b+c;
    }
}
