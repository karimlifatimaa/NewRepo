package com.example.nereust.genericMethods;

public class Main {
    public static void main(String[] args) {
        Integer[] numberArray = {1, 2, 3, 4, 5};
        String[] stringArray = {"Salam", "Dünya", "Java"};

        printArray(numberArray);
        printArray(stringArray);
    }
    public static void printIntArray(Integer[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
    public static void printStringArray(String[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }

    public static <T> void printArray(T[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}
