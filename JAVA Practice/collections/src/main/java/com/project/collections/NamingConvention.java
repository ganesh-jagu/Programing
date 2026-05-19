package com.project.collections;

import java.util.Scanner;

public class NamingConvention {

    public void hostelerDetails(int beds)
    {
        if (beds < hostelerName.length) {
            for (int i = 0; i < beds; i++) {
                System.out.println("Enter the hosteler name:");
                hostelerName[i] = sc.nextLine();
            }
        }
        else
        {
            System.out.println("we dont have " + beds + "beds presently");
        }
    }
public static void main(String[] args) {

        NamingConvention nc=new NamingConvention();
        Scanner sc=new Scanner(System.in);
        int hostelFloors=6;
        int roomsForEachFloor=3;
        int totalRooms=hostelFloors*roomsForEachFloor;
        int numberOfHostelers= totalRooms*4;
        String[] hostelerName = new String[numberOfHostelers];
        System.out.println("Welcome to Our Hostel");
        System.out.println("If you want room");
        boolean replay=sc.hasNextBoolean();
        if (replay)
        {
            System.out.println("How many beds you want");
            int beds=sc.nextInt();
            nc.hostelerDetails(beds);
        }
        else
        {
            System.out.println("what cai help for you");
        }
    }
}
