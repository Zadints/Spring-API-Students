package org.zadints.zadintsapi.repository.sqlite;

import org.zadints.zadintsapi.model.entitie.Cliente;
import org.zadints.zadintsapi.enums.Permission;
import org.zadints.zadintsapi.repository.UserRepository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public class SqliteAuthRepository implements UserRepository {

    private final DataSource dataSource;

    public SqliteAuthRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Optional<Cliente> findByEmail(String email) {
        String sql = """
                
                SELECT uuid, username, email, password, phone, birth_date, permission
                FROM users
                WHERE email = ?;
                
                """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1 , email);

            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) return Optional.empty();

            return Optional.of(new Cliente(
                    UUID.fromString(rs.getString("uuid")),
                    rs.getString("username"),
                    rs.getString("mail"),
                    rs.getString("password"),
                    rs.getString("phone"),
                    LocalDate.parse(rs.getString("birth_date")),
                    Permission.valueOf(rs.getString("permission"))
            ));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
