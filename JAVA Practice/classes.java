class demo{
    int x=5;
}
public class classes{
    public static void main(String args[])
    {
        demo d1=new demo();
         demo d2=new demo();
         d1.x=10;
         System.out.println(d1.x);
         System.out.println(d2.x);
    }
}