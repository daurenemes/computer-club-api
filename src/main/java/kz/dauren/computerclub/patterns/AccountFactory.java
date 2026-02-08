package kz.dauren.computerclub.patterns;

import kz.dauren.computerclub.dto.AccountRequestDto;

import org.springframework.stereotype.Component;

@Component
public class AccountFactory {

    public Account createAccount(AccountRequestDto request) {

        return switch (request.getRole()) {
            case ADMIN -> new AdminAccount.Builder()
                    .withUsername(request.getUsername())
                    .withEmail(request.getEmail())
                    .withBalance(request.getInitialBalance())
                    .build();

            case CLIENT -> new ClientAccount.Builder()
                    .withUsername(request.getUsername())
                    .withEmail(request.getEmail())
                    .withBalance(request.getInitialBalance())
                    .build();
        };
    }
}