package ru.chupaychups.social_network.repo;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ru.chupaychups.social_network.domain.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<User> ROW_MAPPER = (rs, rowNum) -> mapRow(rs);

    private static User mapRow(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getLong("id"));
        user.setLogin(rs.getString("login"));
        user.setPasswordHash(rs.getString("password_hash"));
        return user;
    }

    public Optional<User> findByLogin(String login) {
        String sql = "SELECT id, login, password_hash FROM SN_USER WHERE login = ?";
        return jdbcTemplate.query(sql, ROW_MAPPER, login).stream().findFirst();
    }

    public void save(User user) {
        String sql = "INSERT INTO SN_USER (login, password_hash) VALUES (?, ?)";
        jdbcTemplate.update(sql, user.getLogin(), user.getPasswordHash());
    }
}