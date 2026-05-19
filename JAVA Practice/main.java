import java.util.*;
class Calculator{
    public int add(int a, int b){
        return a+b;
        }
    public int subsubtract(int a, int b){
        return a-b;
        }
    public int multiply(int a, int b){
        return a*b;
        }
    public int divide(int a, int b){
        return a/b;
        }
    public void display(int n)
    {
        System.out.println(n);
    }
}
public class main{
    public static void main(String args[])
    {
       Scanner scn= new Scanner(System.in);
        Calculator calc= new Calculator();
        System.out.println("Enter the first number");
        int x= scn.nextInt();
        System.out.println("Enter the second number");
        int y= scn.nextInt();
        int add= calc.add(x,y);
         int subsubtract= calc.subsubtract(x,y);
          int multiply= calc.multiply(x,y);
           int divide= calc.divide(x,y);
        calc.display(add);
        calc.display(subsubtract);
        calc.display(multiply);
        calc.display(divide);
    }
}