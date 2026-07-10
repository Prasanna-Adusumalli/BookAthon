package com.staffs.bookstore.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CredentialsDTO {
    @Email(message = "Email is not in the correct format")
    private final String email;
    @NotBlank(message = "Password cannot be blank")
    private final String password;
}
