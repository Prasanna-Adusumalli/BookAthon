package com.staffs.bookstore.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class NewOrderDTO {
    private final int orderId;
    @NotNull
    private final int accountId;
    private final List<OrderDetailDTO> orderDetails;
    private final int assignedDriverId;
    private final String status;
}
