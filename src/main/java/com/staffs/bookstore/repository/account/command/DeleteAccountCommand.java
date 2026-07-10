package com.staffs.bookstore.repository.account.command;

import com.staffs.bookstore.repository.account.AccountRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteAccountCommand implements Command {
    private final AccountRepository accountRepository;
    private final int id;

    @Override
    public Object execute() {
        if (accountRepository.existsById(id)) {
            try {
                accountRepository.deleteById(id);
                return true;
            } catch (Exception e) {
                e.printStackTrace(System.err);
                return false;
            }
        }
        return false;

    }
}
