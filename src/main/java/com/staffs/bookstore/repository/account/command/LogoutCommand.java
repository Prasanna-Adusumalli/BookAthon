package com.staffs.bookstore.repository.account.command;

import com.staffs.bookstore.entity.Account;
import com.staffs.bookstore.repository.account.AccountRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class LogoutCommand implements Command {
    private final AccountRepository accountRepository;
    private final int id;

    @Override
    public Object execute() {
        Account account = accountRepository.findById(id).orElse(null);
        if (account != null && account.getToken() != null) {
            account.setToken(null);
            accountRepository.save(account);
        }

        return null;
    }
}
