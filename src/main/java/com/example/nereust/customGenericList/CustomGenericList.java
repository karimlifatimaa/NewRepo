package com.example.nereust.customGenericList;

public class CustomGenericList<T> {

    private T[] genericList;
    private int size;
    private int index;

    public CustomGenericList(int size) {
        this.genericList =(T[]) new Object[size];
        this.size = size;
        this.index = 0;
    }

    public void add(T obj){
        if(index < size) {
            genericList[index] = obj;
            index++;
        }else {
            System.out.println("The list is full");
        }
    }
    public void getAll(){
        for(T obj : genericList){
            System.out.println(obj);
        }
    }
}
