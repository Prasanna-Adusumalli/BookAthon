package com.staffs.bookstore.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class AccountDTO {
    private final int id;
    private final String firstName;
    private final String lastName;
    private final String contactNumber;
    private final String address;
    private final String email;
    private final String password;
    private final String role;
    private final String token;
}
