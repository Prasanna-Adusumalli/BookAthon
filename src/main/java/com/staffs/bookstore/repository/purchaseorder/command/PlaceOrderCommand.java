package com.staffs.bookstore.repository.purchaseorder.command;

import com.staffs.bookstore.dto.NewOrderDTO;
import com.staffs.bookstore.dto.OrderDetailDTO;
import com.staffs.bookstore.entity.Account;
import com.staffs.bookstore.entity.Book;
import com.staffs.bookstore.entity.OrderDetail;
import com.staffs.bookstore.entity.PurchaseOrder;
import com.staffs.bookstore.repository.account.AccountRepository;
import com.staffs.bookstore.repository.book.BookRepository;
import com.staffs.bookstore.repository.purchaseorder.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class PlaceOrderCommand implements Command {
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final BookRepository bookRepository;
    private final AccountRepository accountRepository;
    private final NewOrderDTO newOrderDTO;

    @Override
    public Object execute() {
        List<OrderDetailDTO> orderDetailList = newOrderDTO.getOrderDetails();
        List<OrderDetail> orderDetails = new ArrayList<>();
        for (OrderDetailDTO detailDTO : orderDetailList) {
            OrderDetail detail = new OrderDetail();
            //To load the Book related to each order detail
            Book orderedBook = bookRepository.findById(detailDTO.getBookId()).get();
            detail.setBook(orderedBook);
            orderDetails.add(detail);
        }
        //To load the account related to purchase order
        Account account = accountRepository.findById(newOrderDTO.getAccountId()).get();

        PurchaseOrder purchaseOrder = new PurchaseOrder();
        purchaseOrder.setAccount(account);
        purchaseOrder.setOrderDetailList(orderDetails);
        purchaseOrder.setAssignedDriverId(newOrderDTO.getAssignedDriverId());
        purchaseOrder.setStatus(newOrderDTO.getStatus());
        return purchaseOrderRepository.save(purchaseOrder);
    }
}
