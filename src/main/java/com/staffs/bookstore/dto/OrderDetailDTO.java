package com.staffs.bookstore.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class OrderDetailDTO {
    private final int bookId;
    private final String bookTitle;
    private final String author;
}
