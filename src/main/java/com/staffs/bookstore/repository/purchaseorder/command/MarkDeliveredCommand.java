package com.staffs.bookstore.repository.purchaseorder.command;

import com.staffs.bookstore.entity.PurchaseOrder;
import com.staffs.bookstore.repository.purchaseorder.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class MarkDeliveredCommand implements Command {
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final int orderId;

    @Override
    public Object execute() {
        if (purchaseOrderRepository.existsById(orderId)) {
            PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(orderId).get();
            purchaseOrder.setStatus("DELIVERED");
            return purchaseOrderRepository.save(purchaseOrder);
        }
        return null;
    }
}
