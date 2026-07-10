package com.staffs.bookstore.repository.purchaseorder.command;

import com.staffs.bookstore.dto.NewOrderDTO;
import com.staffs.bookstore.entity.EntityFactory;
import com.staffs.bookstore.repository.account.AccountRepository;
import com.staffs.bookstore.repository.book.BookRepository;
import com.staffs.bookstore.repository.orderdetail.OrderDetailRepository;
import com.staffs.bookstore.repository.purchaseorder.PurchaseOrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import static com.staffs.bookstore.repository.purchaseorder.command.Command.*;

@Component("orderCF")
@AllArgsConstructor
public class CommandFactory {
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final BookRepository bookRepository;
    private final AccountRepository accountRepository;
    private final EntityFactory entityFactory;

    public Command create(int commandCode, Object... params) {
        switch (commandCode) {
            case GET_ORDER_SUMMARY:
                return new GetOrderSummaryCommand(purchaseOrderRepository);
            case GET_ORDER_DETAILS:
                return new GetOrderDetailsCommand(purchaseOrderRepository, (Integer) params[0]);
            case PLACE_ORDER:
                return new PlaceOrderCommand(purchaseOrderRepository, bookRepository, accountRepository, (NewOrderDTO) params[0]);
            case DELETE_ORDER:
                return new DeleteOrderCommand(purchaseOrderRepository, orderDetailRepository, (Integer) params[0]);
            case MARK_DELIVERED:
                return new MarkDeliveredCommand(purchaseOrderRepository, (Integer) params[0]);
        }
        return null;
    }
}
