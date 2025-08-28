package com.example.nereust.customGenericList;

public class Book {
    private int id;
    private static int nextId = 1;
    private String name;
    private String author;

    public Book(String name, String author) {
        id=nextId++;
        this.name = name;
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", author='" + author + '\'' +
                '}';
    }
}
