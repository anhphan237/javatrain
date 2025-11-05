package com.example.trainJava;

public class Train {
    public static void main(String[] args) {
        String result = printValue("Hello", "Done");
        System.out.println(result);
    }

    public static <T, R> R printValue(T value, R result) {
        System.out.println(value + " is a: " + result);
        return result;
    }
}


