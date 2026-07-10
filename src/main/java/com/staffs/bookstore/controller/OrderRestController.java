package com.staffs.bookstore.controller;

import com.staffs.bookstore.dto.NewOrderDTO;
import com.staffs.bookstore.dto.PurchaseOrderDTO;
import com.staffs.bookstore.service.OrderService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/order")
@AllArgsConstructor
@Validated
public class OrderRestController {

    @Autowired
    private final OrderService orderService;

    @GetMapping(path = "all")
    public List<PurchaseOrderDTO> getSummaryOfAllOrders() {
        return orderService.getSummaryOfAllOrders();
    }

    @GetMapping(path = "id/{id}")
    public PurchaseOrderDTO getOrderDetail(@PathVariable(name = "id")
                                           @Min(value = 1, message = "Book Id must be greater than zero") int orderId) {
        return orderService.getOrderDetails(orderId);
    }

    @PostMapping(path = "placeorder")
    public PurchaseOrderDTO placeOrder(@Valid @RequestBody NewOrderDTO newOrderDTO) {
        return orderService.placeOrder(newOrderDTO);
    }

    @DeleteMapping(path = "delete/{id}")
    public boolean deleteOrder(@PathVariable(name = "id")
                               @Min(value = 1, message = "Book Id must be greater than zero") int orderId) {
        return orderService.deleteOrder(orderId);
    }

    @PutMapping(path = "deliver/{id}")
    public PurchaseOrderDTO markDelivered(@PathVariable(name = "id")
                                          @Min(value = 1, message = "Book Id must be greater than zero") int orderId) {
        return orderService.markDelivered(orderId);
    }
}
