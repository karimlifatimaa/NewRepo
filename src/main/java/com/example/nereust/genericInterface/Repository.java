package com.example.nereust.genericInterface;

public interface Repository<T> {
    void save(T entity);
    T findById(int id);
}
