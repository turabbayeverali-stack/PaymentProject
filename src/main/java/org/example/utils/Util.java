package org.example.utils;

import java.util.Scanner;

public class Util {
    public static String getStr(String text){
        System.out.println(text + ": ");
        return new Scanner(System.in).nextLine();
    }

    public static int getInt(String text){
        System.out.println(text + ": ");
        return new Scanner(System.in).nextInt();
    }

    public static long getLong(String text){
        System.out.println(text + ": ");
        return new Scanner(System.in).nextLong();
    }

    public static String currentuserId;

}
