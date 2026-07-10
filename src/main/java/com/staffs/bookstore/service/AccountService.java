package com.staffs.bookstore.service;

import com.staffs.bookstore.dto.AccountDTO;
import com.staffs.bookstore.dto.CredentialsDTO;
import com.staffs.bookstore.dto.NewAccountDTO;

public interface AccountService {
    AccountDTO getAccountDetails(int accountId);

    AccountDTO login(CredentialsDTO credentialsDTO);

    AccountDTO register(NewAccountDTO newAccountDTO);

    AccountDTO updatePassword(int id, String password);

    AccountDTO updateAddress(int id, String address);

    boolean deleteAccount(int id);

    void logout(int id);
}
