package com.staffs.bookstore.repository.account.command;

import com.staffs.bookstore.dto.CredentialsDTO;
import com.staffs.bookstore.entity.Account;
import com.staffs.bookstore.repository.account.AccountRepository;
import com.staffs.bookstore.repository.util.StringHasher;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;

@RequiredArgsConstructor
public class LoginCommand implements Command {
    private final AccountRepository accountRepository;
    private final CredentialsDTO credentialsDTO;
    private final StringHasher stringHasher;

    @Override
    public Object execute() {
        Account account = accountRepository.findByEmail(credentialsDTO.getEmail()).orElse(null);

        if (account != null && account.getPassword().equals(credentialsDTO.getPassword())) {
            String token =
                    stringHasher.hashString(
                            account.getEmail() + ":" + LocalDate.now().toString());
            account.setToken(token);
            account = accountRepository.save(account);
            return account;
        }

        return null;
    }
}
