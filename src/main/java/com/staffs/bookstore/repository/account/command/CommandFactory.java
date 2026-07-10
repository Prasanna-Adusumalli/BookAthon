package com.staffs.bookstore.repository.account.command;

import com.staffs.bookstore.dto.CredentialsDTO;
import com.staffs.bookstore.dto.NewAccountDTO;
import com.staffs.bookstore.entity.EntityFactory;
import com.staffs.bookstore.repository.account.AccountRepository;
import com.staffs.bookstore.repository.address.AddressRepository;
import com.staffs.bookstore.repository.util.StringHasher;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import static com.staffs.bookstore.repository.account.command.Command.*;

@Component("accountCF")
@AllArgsConstructor
public class CommandFactory {
    private final AccountRepository accountRepository;
    private final AddressRepository addressRepository;
    private final StringHasher stringHasher;
    private final EntityFactory entityFactory;

    public Command create(int commandCode, Object... params) {
        switch (commandCode) {
            case LOGIN:
                return new LoginCommand(accountRepository,
                        (CredentialsDTO) params[0], stringHasher);
            case REGISTER:
                return new RegisterAccountCommand(accountRepository, addressRepository, entityFactory, (NewAccountDTO) params[0]);
            case DELETE:
                return new DeleteAccountCommand(accountRepository, (Integer) params[0]);
            case GET_DETAILS:
                return new GetAccountDetailsCommand(accountRepository, (Integer) params[0]);
            case UPDATE_PASSWORD:
                return new UpdatePasswordCommand(accountRepository, (Integer) params[0], (String) params[1]);
            case UPDATE_ADDRESS:
                return new UpdateAddressCommand(accountRepository, addressRepository, entityFactory, (Integer) params[0], (String) params[1]);
            case LOGOUT:
                return new LogoutCommand(accountRepository, (Integer) params[0]);
            case CHECK_CREDENTIALS:
                return new CheckCredentialsCommand(accountRepository, (String) params[0]);
            default:
                return null;
        }
    }
}
