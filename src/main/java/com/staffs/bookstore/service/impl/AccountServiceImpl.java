package com.staffs.bookstore.service.impl;

import com.staffs.bookstore.dto.AccountDTO;
import com.staffs.bookstore.dto.CredentialsDTO;
import com.staffs.bookstore.dto.DTOFactory;
import com.staffs.bookstore.dto.NewAccountDTO;
import com.staffs.bookstore.entity.Account;
import com.staffs.bookstore.repository.account.AccountRepository;
import com.staffs.bookstore.repository.account.command.Command;
import com.staffs.bookstore.repository.account.command.CommandFactory;
import com.staffs.bookstore.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final DTOFactory dtoFactory;
    @Autowired
    @Qualifier("accountCF")
    private final CommandFactory commandFactory;

    @Override
    public AccountDTO getAccountDetails(int accountId) {

        return dtoFactory.createAccountDTO((Account) commandFactory.create(Command.GET_DETAILS, accountId).execute());
    }

    @Override
    public AccountDTO login(CredentialsDTO credentialsDTO) {
        return dtoFactory.createAccountDTO((Account) commandFactory.create(Command.LOGIN, credentialsDTO).execute());
    }

    @Override
    public AccountDTO register(NewAccountDTO newAccountDTO) {
        return dtoFactory.createAccountDTO((Account) commandFactory.create(Command.REGISTER, newAccountDTO).execute());
    }

    @Override
    public AccountDTO updatePassword(int id, String password) {
        return dtoFactory.createAccountDTO((Account) commandFactory.create(Command.UPDATE_PASSWORD, id, password).execute());
    }

    @Override
    public AccountDTO updateAddress(int id, String address) {
        return dtoFactory.createAccountDTO((Account) commandFactory.create(Command.UPDATE_ADDRESS, id, address).execute());
    }
    
    @Override
    public boolean deleteAccount(int id) {
        return (Boolean) commandFactory.create(Command.DELETE, id).execute();
    }

    @Override
    public void logout(int id) {
        commandFactory.create(Command.LOGOUT, id).execute();
    }
}
