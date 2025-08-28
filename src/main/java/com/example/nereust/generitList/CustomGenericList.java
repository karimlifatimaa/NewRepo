package com.example.nereust.generitList;

public class CustomGenericList<T> {
    private T[] customGenericList;
    private int size;
    private int index;

    public CustomGenericList(int size) {
        customGenericList = (T[]) new Object[size];
        this.size = size;
        this.index = 0;
    }
    public void add(T item) {
        if(index<size){
            customGenericList[index] = item;
            index++;
        }else{
            System.out.println("Array is full");
        }
    }
    public void getAll(){
        for (int i = 0; i < size; i++) {
            System.out.println(customGenericList[i]);
        }
    }
    public T get(int index){
        return customGenericList[index];
    }
}
