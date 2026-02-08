package kz.dauren.computerclub.dto;

import kz.dauren.computerclub.model.Account;

public class AccountResponseDto {

    private Long id;
    private String username;
    private String email;
    private double balance;
    private String role;

    public static AccountResponseDto from(Account account) {
        AccountResponseDto dto = new AccountResponseDto();
        dto.id = account.getId();
        dto.username = account.getUsername();
        dto.email = account.getEmail();
        dto.balance = account.getBalance();
        dto.role = account.getRole().name();
        return dto;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public double getBalance() {
        return balance;
    }

    public String getRole() {
        return role;
    }
}