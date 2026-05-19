package com.project.collections;

public class loops {
    public static void main(String[] args) {
        int[] a= {1,2,3,4,5,6,7,8,9};
//        System.out.println(a[0]);
//        for(int i=0;i<a.length;i++)
//        {
//            System.out.println(a[i]);
//        }
//        for(Integer j:a)
//        {
//            System.out.println(j);
//        }
       // int x=0;
        //y=a.length;
//        while (x<a.length)
//        {
//            System.out.println(a[x]);
//            x++;
//        }
        int i=0;
        int j=0;
        outer:
        for (i = 0; i < 10; i++) {
            for (j = 0; j < 10; j++) {
                if(i==2 && j==2)
                {
                    //break outer;// it break outer loop also
                    System.out.println("the destination");
                    break outer;
//                    System.out.println("continue");
                }
               System.out.println(j);

            }

        }

    }
}
