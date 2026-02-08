package kz.dauren.computerclub.model;

public abstract class Account {

    protected Long id;
    protected String username;
    protected String email;
    protected double balance;
    protected AccountRole role;

    protected Account(Builder<?> builder) {
        this.id = builder.id;
        this.username = builder.username;
        this.email = builder.email;
        this.balance = builder.balance;
        this.role = builder.role;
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

    public AccountRole getRole() {
        return role;
    }

    public void addBalance(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.balance += amount;
    }

    public abstract static class Builder<T extends Builder<T>> {
        private Long id;
        private String username;
        private String email;
        private double balance;
        private AccountRole role;

        public T withId(Long id) {
            this.id = id;
            return self();
        }

        public T withUsername(String username) {
            this.username = username;
            return self();
        }

        public T withEmail(String email) {
            this.email = email;
            return self();
        }

        public T withBalance(double balance) {
            this.balance = balance;
            return self();
        }

        protected void withRole(AccountRole role) {
            this.role = role;
        }

        protected abstract T self();
        public abstract Account build();
    }
}