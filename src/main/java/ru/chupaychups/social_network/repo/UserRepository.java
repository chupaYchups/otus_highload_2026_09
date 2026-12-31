package ru.chupaychups.social_network.repo;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import ru.chupaychups.social_network.domain.User;
import ru.chupaychups.social_network.dto.UserResponse;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;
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
        user.setFirstName(rs.getString("first_name"));
        user.setSecondName(rs.getString("second_name"));
        user.setBirthdate(rs.getObject("birthdate", LocalDate.class));
        user.setBiography(rs.getString("biography"));
        user.setCity(rs.getString("city"));
        return user;
    }

    public Optional<User> findById(Long id) {
        String sql = "SELECT * FROM SN_USER WHERE id = ?";
        return jdbcTemplate.query(sql, ROW_MAPPER, id).stream().findFirst();
    }

    public Long save(User user) {
        String sql = """
            INSERT INTO SN_USER (password_hash, first_name, second_name, birthdate, biography, city)
            VALUES (?, ?, ?, ?, ?, ?)
            """;
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
            ps.setString(1, user.getPasswordHash());
            ps.setString(2, user.getFirstName());
            ps.setString(3, user.getSecondName());
            ps.setObject(4, user.getBirthdate());
            ps.setString(5, user.getBiography());
            ps.setString(6, user.getCity());
            return ps;
        }, keyHolder);
        return keyHolder.getKey().longValue();
    }

    public List<UserResponse> search(String firstNamePrefix, String secondNamePrefix) {
        String sql = """
                SELECT id, first_name, second_name, birthdate, biography, city
                FROM sn_user
                WHERE first_name LIKE ? AND second_name LIKE ?
                ORDER BY id
                """;

        String firstNamePattern = firstNamePrefix + "%";
        String secondNamePattern = secondNamePrefix + "%";

        return jdbcTemplate.query(sql, (rs, rowNum) -> new UserResponse(
                String.valueOf(rs.getLong("id")),
                rs.getString("first_name"),
                rs.getString("second_name"),
                rs.getObject("birthdate", LocalDate.class),
                rs.getString("biography"),
                rs.getString("city")
        ), firstNamePattern, secondNamePattern);
    }
}