package com.staffs.bookstore.repository.account.command;

import com.staffs.bookstore.dto.NewAccountDTO;
import com.staffs.bookstore.entity.Account;
import com.staffs.bookstore.entity.Address;
import com.staffs.bookstore.entity.EntityFactory;
import com.staffs.bookstore.repository.account.AccountRepository;
import com.staffs.bookstore.repository.address.AddressRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class RegisterAccountCommand implements Command {
    private final AccountRepository accountRepository;
    private final AddressRepository addressRepository;
    private final EntityFactory entityFactory;
    private final NewAccountDTO newAccountDTO;


    @Override
    public Object execute() {
        Account newAccount = entityFactory.create(newAccountDTO);
        //To check if the email id of new account already exists
        if (emailAlreadyUsed(newAccount.getEmail())) {
            return null;
        }
        //To check if the address of new account already exists
        Address address = newAccount.getAddress();
        Address existingAddress =
                addressRepository
                        .findByHouseNumberAndStreetAndPostcode(
                                address.getHouseNumber(), address.getStreet(),
                                address.getPostcode());
        //If address already exists reusing the same address
        //If not create new address and use it
        if (existingAddress != null) {
            newAccount.setAddress(existingAddress);
        } else {
            Address newAddress =
                    addressRepository.save(address);
            newAccount.setAddress(newAddress);
        }
        return accountRepository.save(newAccount);
    }

    private boolean emailAlreadyUsed(String email) {
        return accountRepository.findByEmail(email).orElse(null) != null;
    }
}
