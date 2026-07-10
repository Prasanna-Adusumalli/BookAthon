package com.staffs.bookstore.dto;

import com.staffs.bookstore.entity.Account;
import com.staffs.bookstore.entity.Book;
import com.staffs.bookstore.entity.OrderDetail;
import com.staffs.bookstore.entity.PurchaseOrder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DTOFactory {
    public BookDTO createBookDTO(Book b) {
        BookDTO bookDTO =
                new BookDTO(
                        b.getId(),
                        b.getTitle(),
                        b.getAuthor().toString(), b.getPrice(), b.getQuantity());
        return bookDTO;
    }

    public AccountDTO createAccountDTO(Account account) {
        AccountDTO accountDTO = new AccountDTO(account.getAccountId(), account.getFirstName(), account.getLastName(),
                account.getContactNumber(), account.getAddress().toString(), account.getEmail(), account.getPassword(), account.getRole(), account.getToken());
        return accountDTO;
    }

    public PurchaseOrderDTO createOrderDTO(PurchaseOrder order) {
        List<OrderDetailDTO> detailDTOS = new ArrayList<>();
        for (OrderDetail detail : order.getOrderDetailList()) {
            OrderDetailDTO detailDTO = createOrderDetailDTO(detail);
            detailDTOS.add(detailDTO);
        }
        PurchaseOrderDTO orderDTO = new PurchaseOrderDTO(order.getOrderId(), order.getAccount().getAccountId(), detailDTOS, order.getAssignedDriverId(), order.getStatus());
        return orderDTO;
    }

    private OrderDetailDTO createOrderDetailDTO(OrderDetail detail) {
        OrderDetailDTO detailDTO = new OrderDetailDTO(detail.getBook().getId(), detail.getBook().getTitle(), detail.getBook().getAuthor().toString());
        return detailDTO;
    }
}
