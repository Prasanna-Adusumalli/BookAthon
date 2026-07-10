package com.staffs.bookstore.repository.purchaseorder.command;

import com.staffs.bookstore.repository.orderdetail.OrderDetailRepository;
import com.staffs.bookstore.repository.purchaseorder.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteOrderCommand implements Command {
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final int orderId;

    @Override
    public Object execute() {
        if (purchaseOrderRepository.existsById(orderId)) {
            try {
                purchaseOrderRepository.deleteById(orderId);
                return true;
            } catch (Exception e) {
                e.printStackTrace(System.err);
                return false;
            }
        }
        return false;
    }
}
