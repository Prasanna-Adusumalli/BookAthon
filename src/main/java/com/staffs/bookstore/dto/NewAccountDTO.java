package com.staffs.bookstore.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class NewAccountDTO {
    private final int id;
    @NotBlank(message = "First Name cannot be blank")
    private final String firstName;
    @NotBlank(message = "Last Name cannot be blank")
    private final String lastName;
    @NotBlank(message = "contact number cannot be blank")
    private final String contactNumber;
    @NotBlank(message = "Address cannot be blank")
    private final String address;
    @NotBlank(message = "email cannot be blank")
    private final String email;
    @NotBlank(message = "password cannot be blank")
    private final String password;
    @NotBlank(message = "Role cannot be blank")
    private final String role;
    private final String token;
}
