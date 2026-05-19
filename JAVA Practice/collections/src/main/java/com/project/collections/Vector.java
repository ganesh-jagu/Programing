package com.project.collections;

public class Vector {
    public static void main(String[] args) {
    // vector class
        java.util.Vector v=new java.util.Vector<>();
        v.add(1);
        v.add(2);
        v.add("three");
        v.set(1,7);
        System.out.println(v.get(2));
        System.out.println(v.contains("three"));
        v.remove(1);
        System.out.println(v);
        v.removeAll(v);
        System.out.println(v);
        v.clear();
        System.out.println(v);

    }
}