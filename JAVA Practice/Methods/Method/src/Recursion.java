import java.sql.SQLOutput;

public class Recursion {
    public static void main(String[] args) {
        System.out.println(fact(5));
    }
    static int fact(int a)
    {
        if(a==0||a==1)
        {
            return 1;
        }
        return fact(a-1);
    }
}
