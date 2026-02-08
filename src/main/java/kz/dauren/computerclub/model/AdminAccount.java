package kz.dauren.computerclub.model;

public class AdminAccount extends Account {

    private AdminAccount(Builder builder) {
        super(builder);
    }

    public static class Builder extends Account.Builder<Builder> {

        @Override
        protected Builder self() {
            return this;
        }

        @Override
        public AdminAccount build() {
            withRole(AccountRole.ADMIN);
            return new AdminAccount(this);
        }
    }
}