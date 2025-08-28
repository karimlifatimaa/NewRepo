package com.example.nereust.customGenericList;

public class BookList {
    private Book[] books;
    private int size;
    private int index;
    public BookList(int size ) {
        books = new Book[size];
        index = 0;
        this.size = size;
    }

    public void add(Book book) {
        if(index < size) {
            books[index] = book;
            index++;
        }else {
            throw new IndexOutOfBoundsException();
        }
    }
    public Book get(int index) {
        return books[index];
    }
    public void getAll(){
        for(int i = 0; i < size; i++) {
            System.out.println(books[i]);
        }
    }
}
