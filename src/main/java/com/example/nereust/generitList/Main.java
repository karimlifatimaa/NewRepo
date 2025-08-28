package com.example.nereust.generitList;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        String[] names = {"John Doe", "Jane Doe"};
        Integer[] yas = {23,45,27};

      printArray(names);
      printArray(yas);

    }

    public static <T> void printArray(T[] array){
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}
