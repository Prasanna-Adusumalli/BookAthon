package com.staffs.bookstore.repository.account.command;

public interface Command {
    int LOGIN = 1;
    int REGISTER = 2;
    int DELETE = 3;
    int GET_DETAILS = 4;
    int UPDATE_PASSWORD = 5;
    int UPDATE_ADDRESS = 6;
    int LOGOUT = 7;
    int CHECK_CREDENTIALS = 8;

    Object execute();
}
