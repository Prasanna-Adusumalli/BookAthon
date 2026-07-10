package com.staffs.bookstore.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class PurchaseOrderDTO {
    private final int orderId;
    private final int accountId;
    private final List<OrderDetailDTO> orderDetails;
    private final int assignedDriverId;
    private final String status;
}
