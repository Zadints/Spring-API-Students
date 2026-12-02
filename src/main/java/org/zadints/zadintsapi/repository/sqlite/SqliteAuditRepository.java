package org.zadints.zadintsapi.repository.sqlite;

import org.springframework.stereotype.Repository;
import org.zadints.zadintsapi.model.entitie.Audit;
import org.zadints.zadintsapi.model.repository.AuditRepository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class SqliteAuditRepository implements AuditRepository {

    private final DataSource dataSource;

    public SqliteAuditRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void addLogs(Audit audit){
        String sql = "INSERT INTO audit (audit_uuid, audit_message, audit_time) VALUES (?,?,?)";

        try(Connection conn = dataSource.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, audit.getUuid().toString());
            stmt.setString(2, audit.getMessage());
            stmt.setString(3, audit.getCreateAt().toString());

            stmt.execute();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
