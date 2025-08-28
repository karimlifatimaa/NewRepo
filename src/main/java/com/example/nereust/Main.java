package com.example.nereust;


import java.util.ArrayList;
import java.util.Locale;

public class Main {
    public static void main(String[] args)  {

        ArrayList<String> names = new ArrayList<>();
        names.add("John");
        names.add("Jane");
        names.add("Bob");
        names.add("Mary");
        System.out.println(names);
        for(Object name : names) {
            String name1 = (String) name;
            System.out.println(name1.toLowerCase(Locale.ROOT));
        }


    }
}
