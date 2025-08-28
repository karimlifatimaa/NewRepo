package com.example.nereust.customGenericList;

public class Student {
    private static int nextId = 1;
    private int id;
    private String name;
    public Student(String name) {
        this.id = nextId++;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
