package com.staffs.bookstore.repository.purchaseorder.command;

public interface Command {
    int GET_ORDER_SUMMARY = 1;
    int GET_ORDER_DETAILS = 2;
    int PLACE_ORDER = 3;
    int DELETE_ORDER = 4;
    int MARK_DELIVERED = 5;

    Object execute();
}
