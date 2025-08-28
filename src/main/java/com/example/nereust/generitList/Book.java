package com.example.nereust.generitList;

import java.util.ArrayList;

public class Book {

    private String name ;
    private int id;
    private static int nextId = 1;

    public Book(String name) {
        id= nextId++;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Book{" +
                "name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}
