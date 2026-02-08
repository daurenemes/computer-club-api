package kz.dauren.computerclub.repository;

import kz.dauren.computerclub.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountMapper {

    public static Account map(ResultSet rs) throws SQLException {

        AccountRole role =
                AccountRole.valueOf(rs.getString("role"));

        return switch (role) {
            case ADMIN -> new AdminAccount.Builder()
                    .withId(rs.getLong("id"))
                    .withUsername(rs.getString("username"))
                    .withEmail(rs.getString("email"))
                    .withBalance(rs.getDouble("balance"))
                    .build();

            case CLIENT -> new ClientAccount.Builder()
                    .withId(rs.getLong("id"))
                    .withUsername(rs.getString("username"))
                    .withEmail(rs.getString("email"))
                    .withBalance(rs.getDouble("balance"))
                    .build();
        };
    }
}