package kz.dauren.computerclub.repository;

import kz.dauren.computerclub.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ComputerMapper {

    public static Computer map(ResultSet rs) throws SQLException {

        String type = rs.getString("type");

        return switch (type) {
            case "GamingComputer" ->
                    new GamingComputer(
                            rs.getLong("id"),
                            rs.getString("name")
                    );
            case "OfficeComputer" ->
                    new OfficeComputer(
                            rs.getLong("id"),
                            rs.getString("name")
                    );
            default ->
                    throw new IllegalArgumentException("Unknown computer type");
        };
    }
}