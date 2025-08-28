package com.example.nereust.generitList;

public class Student {
    private String name ;
    private int id;
    private static int nextId = 1;

    public Student(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}
