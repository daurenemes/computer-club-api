package kz.dauren.computerclub.repository;

import kz.dauren.computerclub.model.Session;
import kz.dauren.computerclub.patterns.DatabaseSingleton;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class SessionRepository {

    private final Connection connection =
            DatabaseSingleton.getInstance().getConnection();

    public List<Session> findAll() {
        List<Session> sessions = new ArrayList<>();
        String sql = "SELECT * FROM sessions";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                sessions.add(map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sessions;
    }

    public Session findById(Long id) {
        String sql = "SELECT * FROM sessions WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return map(rs);
            }
            throw new RuntimeException("Session not found");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void save(Session session) {
        String sql = """
                INSERT INTO sessions(account_id, computer_id, start_time)
                VALUES (?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, session.getAccountId());
            ps.setLong(2, session.getComputerId());
            ps.setTimestamp(3, Timestamp.valueOf(session.getStartTime()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Session session) {
        String sql = """
                UPDATE sessions
                SET end_time = ?, total_cost = ?
                WHERE id = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(session.getEndTime()));
            ps.setDouble(2, session.getTotalCost());
            ps.setLong(3, session.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Session map(ResultSet rs) throws SQLException {
        return new Session.Builder()
                .withId(rs.getLong("id"))
                .withAccountId(rs.getLong("account_id"))
                .withComputerId(rs.getLong("computer_id"))
                .withStartTime(rs.getTimestamp("start_time").toLocalDateTime())
                .withEndTime(
                        rs.getTimestamp("end_time") != null
                                ? rs.getTimestamp("end_time").toLocalDateTime()
                                : null
                )
                .withTotalCost(rs.getDouble("total_cost"))
                .build();
    }
}