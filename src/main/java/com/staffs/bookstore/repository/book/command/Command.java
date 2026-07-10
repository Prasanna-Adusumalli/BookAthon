package com.staffs.bookstore.repository.book.command;

public interface Command {
    int GET_BOOK_LIST = 1;
    int GET_BOOK_BY_ID = 2;
    int GET_BOOK_BY_TITLE = 3;
    int GET_BOOK_BY_AUTHOR = 4;
    int ADD_BOOK = 5;
    int DELETE_BOOK = 6;
    int UPDATE_PRICE = 7;

    Object execute();
}
