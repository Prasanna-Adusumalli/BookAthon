package com.staffs.bookstore.repository.purchaseorder.command;

import com.staffs.bookstore.entity.PurchaseOrder;
import com.staffs.bookstore.repository.purchaseorder.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetOrderSummaryCommand implements Command {
    private final PurchaseOrderRepository purchaseOrderRepository;

    @Override
    public List<PurchaseOrder> execute() {
        return purchaseOrderRepository.findAll();
    }
}
