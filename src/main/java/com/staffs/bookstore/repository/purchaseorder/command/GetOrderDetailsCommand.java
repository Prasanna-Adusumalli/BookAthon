package com.staffs.bookstore.repository.purchaseorder.command;

import com.staffs.bookstore.repository.purchaseorder.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetOrderDetailsCommand implements Command {
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final int orderId;

    @Override
    public Object execute() {
        return purchaseOrderRepository.findById(orderId).get();
    }
}
