package com.project.collections;
import java.util.Scanner;

public class SwitchStatement {
    public static void main(String[] args) {
        int x,y;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the equation Type");
        String calc= sc.next();
        System.out.println("Enter the First number");
        x = sc.nextInt();
        System.out.println("Enter the second number");
        y = sc.nextInt();
        calculations c= new calculations();

        switch (calc){
            case "+": System.out.println("Addition");
                c.add(x,y);
                //System.out.println(x+"+"+y+"="+(x+y));
                break;
             case "-":
                System.out.println("Substraction");
                //System.out.println(x+"-"+y+"="+(x-y));
                c.sub(x,y);
                break;
             case "*":
                System.out.println("multiplication");
                //System.out.println(x+"*"+y+"="+(x*y));
                 c.mul(x,y);
                break;
            case "%":
                System.out.println("Disvision");
                //System.out.println(x+"%"+y+"="+(x%y));
                c.div(x,y);
                break;
            case "/":
                System.out.println("Modulus");
                c.mod(x,y);

        }
    }
}
class calculations
{
    int a,b,c;
   /* int x,y;
    calculations cl= new calculations();
    Scanner s=new Scanner(System.in);
   public int[] values() {
       System.out.println("Enter the First number");
        this.x = s.nextInt();
       System.out.println("Enter the second number");
        this.y = s.nextInt();

      return new int[]{x,y} ;
   }
  /* public int value()
   {
       calculations cl = new calculations();
       int[] z= cl.values();
       int a= z[0];
       int b=z[1];
       int d= a+b;
       return d;

   } */
   public void add(int a,int b)
   {
       /*calculations cl= new calculations();
       //cl.values();
       int[] z= cl.values();
       int a= z[0];
       int b=z[1];
       //int d= a+b;
       int x=a+b;
       System.out.println(a+"+"+b+"="+x);*/
       this.a=a;
       this.b=b;
       c=a+b;
       System.out.println(a+"+"+b+"="+c);

   }
   public void sub(int a,int b)
   {
       c=a-b;
       System.out.println(a+"-"+b+"="+c);
   }
   public void mul(int a,int b)
   {
       c=a*b;
       System.out.println(a+"*"+b+"="+c);
   }
   public void div(int a,int b)
   {
       c=a%b;
       System.out.println(a+"%"+b+"="+c);
   }
   public void mod(int a,int b)
   {
       c=a/b;
       System.out.println(a+"/"+b+"="+c);
   }

}
