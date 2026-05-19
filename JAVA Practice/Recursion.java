import java.util.*;
public class Recursion{
    int fact(int n){
        if(n==0||n==1){
            return 1;
        }
        return n*fact(n-1);
    }
    public static void main(String args[])
    {
       Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int a=sc.nextInt();
       
        System.out.println( new Recursion().fact(a));
    }
}