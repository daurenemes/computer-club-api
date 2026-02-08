package kz.dauren.computerclub.repository;

import kz.dauren.computerclub.patterns.DatabaseSingleton;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ComputerRepository {

    private final Connection connection =
            DatabaseSingleton.getInstance().getConnection();

    public List<Computer> findAll() {
        List<Computer> computers = new ArrayList<>();
        String sql = "SELECT * FROM computers";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                computers.add(ComputerMapper.map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return computers;
    }

    public Computer findById(Long id) {
        String sql = "SELECT * FROM computers WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return ComputerMapper.map(rs);
            }
            throw new RuntimeException("Computer not found");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void save(Computer computer) {
        String sql = """
                INSERT INTO computers(name, type, available, price_per_hour)
                VALUES (?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, computer.getName());
            ps.setString(2, computer.getClass().getSimpleName());
            ps.setBoolean(3, computer.isAvailable());
            ps.setDouble(4, computer.getPricePerHour());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Computer computer) {
        String sql = """
                UPDATE computers
                SET available = ?
                WHERE id = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setBoolean(1, computer.isAvailable());
            ps.setLong(2, computer.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM computers WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}