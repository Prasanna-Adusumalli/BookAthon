package com.staffs.bookstore.controller;

import com.staffs.bookstore.dto.AccountDTO;
import com.staffs.bookstore.dto.CredentialsDTO;
import com.staffs.bookstore.dto.DTOFactory;
import com.staffs.bookstore.dto.NewAccountDTO;
import com.staffs.bookstore.service.AccountService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "account")
@AllArgsConstructor
@Validated
public class AccountRestController {
    @Autowired
    private final AccountService accountService;
    private final DTOFactory dtoFactory;


    @GetMapping(path = "account/{id}")
    public AccountDTO getAccountDetails(@PathVariable("id")
                                        @Min(value = 1, message = "Account Id must be greater than zero") int accountId) {
        return accountService.getAccountDetails(accountId);
    }

    @PostMapping(path = "/register")
    public AccountDTO register(@Valid @RequestBody NewAccountDTO newAccountDTO) {
        return accountService.register(newAccountDTO);
    }

    @PutMapping(path = "/updatepassword/{id}")
    public AccountDTO updatePassword(@PathVariable(name = "id")
                                     @Min(value = 1, message = "Id must be greater than zero") int id,
                                     @RequestParam(name = "password") String password) {
        return accountService.updatePassword(id, password);
    }


    @PutMapping(path = "/updateaddress/{id}")
    public AccountDTO updateAddress(
            @PathVariable(name = "id")
            @Min(value = 1, message = "Id must be greater than zero") int id,
            @Valid @RequestParam(name = "address") @NotBlank(message = "Address cannot be blank") String address) {
        return accountService.updateAddress(id, address);
    }

    @DeleteMapping(path = "/delete/{id}")
    public boolean delete(@PathVariable("id")
                          @Min(value = 1, message = "Account Id must be greater than zero") int accountId) {
        return accountService.deleteAccount(accountId);
    }

    @PostMapping(path = "/login")
    public AccountDTO login(@Valid @RequestBody CredentialsDTO credentialsDTO) {
        return accountService.login(credentialsDTO);
    }

    @PostMapping(path = "/logout/{id}")
    public void logout(@PathVariable("id")
                       @Min(value = 1, message = "Account Id must be greater than zero") int accountId) {
        accountService.logout(accountId);
    }
}
