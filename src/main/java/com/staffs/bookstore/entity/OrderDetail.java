package com.staffs.bookstore.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "order_detail")
public class OrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "detail_id")
    private int id;
    @ManyToOne
    @JoinColumn(name = "order_id")
    private PurchaseOrder order;
    @OneToOne
    @JoinColumn(name = "book_id")
    private Book book;

}
