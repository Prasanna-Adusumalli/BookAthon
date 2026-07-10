package com.staffs.bookstore.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "purchase_order")
public class PurchaseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private int orderId;
    @OneToOne
    @JoinColumn(name = "account_id")
    private Account account;
    private int assignedDriverId;
    private String status;
    @OneToMany(mappedBy = "order")
    private List<OrderDetail> orderDetailList;
}
