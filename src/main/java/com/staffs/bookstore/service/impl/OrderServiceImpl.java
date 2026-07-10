package com.staffs.bookstore.service.impl;

import com.staffs.bookstore.dto.DTOFactory;
import com.staffs.bookstore.dto.NewOrderDTO;
import com.staffs.bookstore.dto.PurchaseOrderDTO;
import com.staffs.bookstore.entity.PurchaseOrder;
import com.staffs.bookstore.repository.purchaseorder.command.Command;
import com.staffs.bookstore.repository.purchaseorder.command.CommandFactory;
import com.staffs.bookstore.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {
    private DTOFactory dtoFactory;
    @Autowired
    @Qualifier("orderCF")
    private CommandFactory commandFactory;

    public List<PurchaseOrderDTO> getSummaryOfAllOrders() {
        List<PurchaseOrderDTO> orderDTOList = new ArrayList<>();
        List<PurchaseOrder> orderList = (List<PurchaseOrder>) commandFactory.create(Command.GET_ORDER_SUMMARY).execute();
        for (PurchaseOrder order : orderList) {
            PurchaseOrderDTO orderDTO = dtoFactory.createOrderDTO(order);
            orderDTOList.add(orderDTO);
        }
        return orderDTOList;
    }

    public PurchaseOrderDTO getOrderDetails(int orderId) {
        PurchaseOrder order = (PurchaseOrder) commandFactory.create(Command.GET_ORDER_DETAILS, orderId).execute();
        return dtoFactory.createOrderDTO(order);
    }

    public PurchaseOrderDTO placeOrder(NewOrderDTO newOrderDTO) {
        PurchaseOrder order = (PurchaseOrder) commandFactory.create(Command.PLACE_ORDER, newOrderDTO).execute();
        return dtoFactory.createOrderDTO(order);
    }

    @Override
    public boolean deleteOrder(int orderId) {
        return (Boolean) commandFactory.create(Command.DELETE_ORDER, orderId).execute();
    }

    public PurchaseOrderDTO markDelivered(int orderId) {
        PurchaseOrder order = (PurchaseOrder) commandFactory.create(Command.MARK_DELIVERED, orderId).execute();
        return dtoFactory.createOrderDTO(order);
    }
}
