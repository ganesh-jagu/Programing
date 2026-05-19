package com.project.collections;
import java.util.ArrayList;
public class WrapperClasses {
    public static void main(String[] args) {
        int a=20;
        //AutoBoxing
        Integer num=a;
        ArrayList<Integer>li=new ArrayList<>();
        li.add(num);
        //unboxing
        int ab=li.get(0);
        System.out.println("the value is"+ab);
    }


}
