package kz.dauren.computerclub.model;

public class ClientAccount extends Account {

    private ClientAccount(Builder builder) {
        super(builder);
    }

    public static class Builder extends Account.Builder<Builder> {

        @Override
        protected Builder self() {
            return this;
        }

        @Override
        public ClientAccount build() {
            withRole(AccountRole.CLIENT);
            return new ClientAccount(this);
        }
    }
}