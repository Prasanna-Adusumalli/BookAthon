package com.staffs.bookstore.repository.account.command;

import com.staffs.bookstore.entity.Account;
import com.staffs.bookstore.repository.account.AccountRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UpdatePasswordCommand implements Command {
    private final AccountRepository accountRepository;
    private final int accountId;
    private final String updatedPassword;

    @Override
    public Object execute() {
        if (accountRepository.existsById(accountId)) {
            Account account = accountRepository.findById(accountId).get();
            account.setPassword(updatedPassword);
            return accountRepository.save(account);
        }
        return null;
    }
}
