package com.library.bookapp.helper;

import com.library.bookapp.data.Book;
import com.library.bookapp.data.User;

import java.util.ArrayList;

public class SessionManager {

    private static User currentUser;

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    private static ArrayList<Book> carts = new ArrayList<>();

    public static ArrayList<Book> getCarts() {
        return carts;
    }

    public static void addCart(Book book) {
        if (carts == null) {
            carts = new ArrayList<>();
        }

        int index = -1;
        for (int i = 0; i < carts.size(); i++) {
            if (carts.get(i).getId() == book.getId()) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            carts.add(book);
        }
    }

    public static void removeBook(Book book) {
        int index = -1;
        for (int i = 0; i < carts.size(); i++) {
            if (carts.get(i).getId() == book.getId()) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            carts.remove(index);
        }
    }
}
