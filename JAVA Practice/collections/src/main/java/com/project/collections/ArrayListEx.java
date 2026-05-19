package com.project.collections;
import java.util.ArrayList;
//import java.util.
public class ArrayListEx {
    public static void main(String[] args) {
        ArrayList<String> a= new ArrayList<>();
        a.add("a");
        a.add("b");
        a.add("c");
        System.out.println(a);
        a.remove("b");
        a.set(0,"jg");
        a.addFirst("jgn");
        a.addLast("nani");
        System.out.println(a.contains("jg"));

        System.out.println(a);
        for (int i = 0; i < a.size(); i++) {
            System.out.println(a.get(i));
        }

        for(String oj:a){
            System.out.println(oj);
        }

    }
}
