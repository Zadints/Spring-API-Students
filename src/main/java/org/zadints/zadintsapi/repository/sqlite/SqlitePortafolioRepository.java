package org.zadints.zadintsapi.repository.sqlite;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.zadints.zadintsapi.model.entitie.Collaborator;
import org.zadints.zadintsapi.exceptions.SqlDatabaseException;
import org.zadints.zadintsapi.model.entitie.Project;
import org.zadints.zadintsapi.model.enums.ProjectStatus;
import org.zadints.zadintsapi.model.enums.ProjectType;
import org.zadints.zadintsapi.model.repository.PortafolioRepository;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

@Repository
public class SqlitePortafolioRepository implements PortafolioRepository {
    private final DataSource dataSource;
    private final JdbcTemplate jdbcTemplate;

    public SqlitePortafolioRepository(DataSource dataSource, JdbcTemplate jdbcTemplate) {
        this.dataSource = dataSource;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Map<String, List<String>> getStackProject() {

        String sql = """
        SELECT project_uuid, stack_name
        FROM stack
        """;

        return jdbcTemplate.query(sql, rs -> {

            Map<String, List<String>> stacks = new HashMap<>();

            while (rs.next()) {
                String uuid = rs.getString("project_uuid");
                String stack = rs.getString("stack_name");

                stacks.computeIfAbsent(
                        uuid,
                        key -> new ArrayList<>()
                ).add(stack);
            }

            return stacks;
        });
    }

    @Override
    public Map<String,List<Collaborator>> getCollaborator(){
        String sql = "SELECT * FROM collaborators";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstm = conn.prepareStatement(sql)) {

            ResultSet result = pstm.executeQuery();
            Map<String,List<Collaborator>> collaborators = new HashMap<>();

            while (result.next()){

                String uuid = result.getString("collaborator_uuid");

                var colab = new Collaborator(
                        UUID.fromString(uuid),
                        result.getString("name"),
                        result.getString("link"),
                        result.getString("description"),
                        result.getBytes("image")
                );

                collaborators.computeIfAbsent(
                        uuid,
                        key -> new ArrayList<>()
                ).add(colab);

            }

            return collaborators;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<Project> getProjects(){
        String sql = "SELECT * FROM projects";

        try(Connection conn = dataSource.getConnection();
            Statement statement = conn.createStatement()) {

            ResultSet result = statement.executeQuery(sql);

            List<Project> projects = new ArrayList<>();

            while (result.next()){
                String uuid = result.getString("project_uuid");
                projects.add(new Project(
                        UUID.fromString(uuid),
                        result.getString("project_name"),
                        ProjectStatus.valueOf(result.getString("project_status")),
                        ProjectType.valueOf(result.getString("project_type")),
                        result.getString("project_problem"),
                        result.getString("project_solution"),
                        result.getString("project_result"),
                        result.getString("project_repository"),
                        result.getBytes("project_image"),
                        result.getString("project_create_by"),
                        LocalDate.parse(result.getString("project_created")),
                        result.getInt("project_commits")
                ));
            }

            return projects;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public boolean isExistProject(String projectName, String repository){
        String sql = "SELECT COUNT(*) FROM projects WHERE project_name = ? OR project_repository = ?";

        try(Connection conn = dataSource.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, projectName);
            stmt.setString(2, repository);

            try (ResultSet result = stmt.executeQuery()) {
                return result.next() && result.getInt(1) > 0;
            }

        }catch (SQLException ex){
            throw new SqlDatabaseException(
                    "Ocurrió un error al intentar validar la existencia " +
                            "del proyecto. por favor comunícate con un administrador");
        }
    }



    @Override
    public Optional<Project> getProject(String uuid){
        String sql1 = "SELECT * FROM projects WHERE project_uuid = ?";
        String sql2 = "SELECT * FROM stack WHERE project_uuid = ?";

        String sql3 = """
                SELECT c.collaborator_uuid, c.name, c.link, c.description, c.image
                FROM collaborator_projects AS p
                INNER JOIN collaborators AS c
                    ON p.collaborator_uuid = c.collaborator_uuid
                WHERE project_uuid = ?
                """;

        try(Connection conn = dataSource.getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement stmt1 = conn.prepareStatement(sql1);
                 PreparedStatement stmt2 = conn.prepareStatement(sql2);
                 PreparedStatement stmt3 = conn.prepareStatement(sql3)) {

                stmt1.setString(1,uuid);
                stmt2.setString(1,uuid);
                stmt3.setString(1,uuid);

                ResultSet result1 = stmt1.executeQuery();
                ResultSet result2 = stmt2.executeQuery();
                ResultSet result3 = stmt3.executeQuery();


                if (!result1.next()) {
                    conn.commit();
                    return Optional.empty();
                }

                var project = new Project(
                        UUID.fromString(uuid),
                        result1.getString("project_name"),
                        ProjectStatus.valueOf(result1.getString("project_status")),
                        ProjectType.valueOf(result1.getString("project_type")),
                        result1.getString("project_problem"),
                        result1.getString("project_solution"),
                        result1.getString("project_result"),
                        result1.getString("project_repository"),
                        result1.getBytes("project_image"),
                        result1.getString("project_create_by"),
                        LocalDate.parse(result1.getString("project_created")),
                        result1.getInt("project_commits")
                );

                List<String> stack = new ArrayList<>();
                while (result2.next()){
                    stack.add(result2.getString("stack_name"));
                }
                List<Collaborator> col = new ArrayList<>();
                while (result3.next()){
                    col.add(new Collaborator(
                            UUID.fromString(result3.getString("collaborator_uuid")),
                            result3.getString("name"),
                            result3.getString("link"),
                            result3.getString("description"),
                            result3.getBytes("image")
                    ));
                }

                project.setStack(stack);
                project.setCollaboratorList(col);
                conn.commit();
                return Optional.of(project);


            }catch (SQLException | RuntimeException e) {

                try {
                    conn.rollback();
                } catch (SQLException rollbackException) {
                    e.addSuppressed(rollbackException);
                }

                throw e;
            }


        } catch (SQLException e) {

            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean isExistCollaborator(String name, String link){
        String sql = "SELECT COUNT(*) FROM collaborators WHERE name = ? OR  link = ?";
        try (Connection conn = dataSource.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, name);
            stmt.setString( 2, link);

            try (ResultSet result = stmt.executeQuery()){
                return result.next() && result.getInt(1) > 0;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void addCollaborator(Collaborator collaborator){
        String sql = """
                INSERT INTO collaborators (collaborator_uuid, name, link, description, image)
                VALUES (?,?,?,?,?)
                """;
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, collaborator.collaborator_uuid().toString());
            stmt.setString( 2, collaborator.name());
            stmt.setString( 3, collaborator.link());
            stmt.setString( 4, collaborator.description());
            stmt.setBytes( 5, collaborator.image());

            stmt.executeQuery();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void addProject(Project project) {
        String sql = """
            INSERT INTO projects (project_uuid, project_name, project_status, project_type, project_problem, 
            project_solution, project_result, project_repository, project_image, project_created, project_create_by)
            VALUES (?,?,?,?,?,?,?,?,?,?,?,?)
            """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, project.getUuid().toString());
            stmt.setString(2, project.getName());
            stmt.setString(3, project.getStatus().toString());
            stmt.setString(4, project.getType().toString());
            stmt.setString(5, project.getProblem());
            stmt.setString(6, project.getSolution());
            stmt.setString(7, project.getResult());
            stmt.setString(8, project.getRepository());
            stmt.setBytes(9, project.getImage());
            stmt.setObject(10, project.getCreateAt());
            stmt.setInt(11, project.getCommits());
            stmt.setString(12, project.getCreateBy());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar el proyecto", e);
        }
    }
    @Override
    public void addRelationProject(UUID project, UUID uuidCollaborators){
        String sql = "INSERT INTO collaborator_projects (project_uuid, collaborator_uuid) VALUES (?,?)" ;
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, project.toString());
            stmt.setString( 2, uuidCollaborators.toString());

            stmt.executeQuery();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void addStackProject(UUID project, String stack){
        String sql = "INSERT INTO stack (project_uuid, stack_name) VALUES (?,?)" ;
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, project.toString());
            stmt.setString( 2, stack);

            stmt.executeQuery();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
