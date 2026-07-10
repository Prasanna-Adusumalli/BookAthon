package com.staffs.bookstore.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class NewBookDTO {
    private final int id;
    private final String title;
    private final String authorName;
    private final int price;
    private final int quantity;
}
