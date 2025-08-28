package com.example.nereust.customGenericList;

import java.util.HashMap;
import java.util.Map;

public class Test {
    public static void main(String[] args) {

       BookList list1 = new BookList(3);

       CustomGenericList<Book> list = new CustomGenericList<>(3);

              list.add(new Book("Sefiller","Victor H."));
              list.add(new Book("Sefiller","Victor H."));
              list.add(new Book("Sefiller","Victor H."));
              list.add(new Book("Sefiller","Victor H."));




       list.getAll();


    }
}
