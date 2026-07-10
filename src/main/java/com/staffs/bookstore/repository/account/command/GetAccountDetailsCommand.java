package com.staffs.bookstore.repository.account.command;

import com.staffs.bookstore.repository.account.AccountRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetAccountDetailsCommand implements Command {
    private final AccountRepository accountRepository;
    private final int accountId;

    @Override
    public Object execute() {
        return accountRepository
                .findById(accountId).orElse(null);
    }
}
