package kz.dauren.computerclub.service;

import kz.dauren.computerclub.dto.AccountRequestDto;
import kz.dauren.computerclub.dto.AccountResponseDto;
import kz.dauren.computerclub.model.Account;
import kz.dauren.computerclub.patterns.AccountFactory;
import kz.dauren.computerclub.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final AccountFactory accountFactory;

    public AccountService(AccountRepository accountRepository,
                          AccountFactory accountFactory) {
        this.accountRepository = accountRepository;
        this.accountFactory = accountFactory;
    }

    public List<AccountResponseDto> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(AccountResponseDto::from)
                .toList();
    }

    public AccountResponseDto getAccountById(Long id) {
        Account account = accountRepository.findById(id);
        return AccountResponseDto.from(account);
    }

    public AccountResponseDto createAccount(AccountRequestDto request) {
        Account account = accountFactory.createAccount(request);
        accountRepository.save(account);
        return AccountResponseDto.from(account);
    }

    public void addBalance(Long id, double amount) {
        Account account = accountRepository.findById(id);
        account.addBalance(amount);
        accountRepository.update(account);
    }

    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }
}