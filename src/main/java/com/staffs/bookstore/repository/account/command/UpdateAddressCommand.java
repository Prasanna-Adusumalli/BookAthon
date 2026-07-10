package com.staffs.bookstore.repository.account.command;

import com.staffs.bookstore.entity.Account;
import com.staffs.bookstore.entity.Address;
import com.staffs.bookstore.entity.EntityFactory;
import com.staffs.bookstore.repository.account.AccountRepository;
import com.staffs.bookstore.repository.address.AddressRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UpdateAddressCommand implements Command {
    private final AccountRepository accountRepository;
    private final AddressRepository addressRepository;
    private final EntityFactory entityFactory;
    private final int accountId;
    private final String address;

    @Override
    public Object execute() {
        if (accountRepository.existsById(accountId)) {
            Account account = accountRepository.findById(accountId).get();
            Address newAddress = entityFactory.createAddress(address);
            //To check if existing address already exists
            Address existingAddress =
                    addressRepository
                            .findByHouseNumberAndStreetAndPostcode(
                                    newAddress.getHouseNumber(), newAddress.getStreet(),
                                    newAddress.getPostcode());

            if (existingAddress != null) {
                account.setAddress(existingAddress);
            } else {
                account.setAddress(addressRepository.save(newAddress));
            }
            return accountRepository.save(account);
        }
        return null;
    }
}
