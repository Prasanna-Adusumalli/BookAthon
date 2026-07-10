package com.staffs.bookstore.repository.account.command;

import com.staffs.bookstore.repository.account.AccountRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CheckCredentialsCommand implements Command {
    private final AccountRepository accountRepository;
    private final String token;

    @Override
    public Object execute() {
        return accountRepository.findByToken(token).get();
    }
}
