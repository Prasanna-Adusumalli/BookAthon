package com.staffs.bookstore.service;

import com.staffs.bookstore.dto.NewOrderDTO;
import com.staffs.bookstore.dto.PurchaseOrderDTO;

import java.util.List;

public interface OrderService {
    List<PurchaseOrderDTO> getSummaryOfAllOrders();

    PurchaseOrderDTO getOrderDetails(int id);

    PurchaseOrderDTO placeOrder(NewOrderDTO newOrderDTO);

    PurchaseOrderDTO markDelivered(int orderId);

    boolean deleteOrder(int id);
}
