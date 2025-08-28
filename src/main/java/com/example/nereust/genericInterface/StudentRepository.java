package com.example.nereust.genericInterface;

import com.example.nereust.customGenericList.Student;

public class StudentRepository implements Repository<Student> {
    @Override
    public void save(Student entity) {
        System.out.println("Yaddasa yazildi");
    }

    @Override
    public Student findById(int id) {
        return null;
    }
}
