package ru.vikhrenko;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Testcontainers;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Testcontainers
@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class PostgresIT {
    @Autowired
    private DataSource dataSource;

    @Test
    public void migrationTest_shouldCreateAllRelations_WhenCreateDb() {
        try {
            // Act
            Connection connection = dataSource.getConnection();
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet tables = metaData.getTables(null, null, "car", null);
            ResultSet columnSet = metaData.getColumns(null, null, "car", null);
            Set<String> columns = new HashSet<>();
            while (columnSet.next()) {
                columns.add(columnSet.getString("COLUMN_NAME"));
            }

            // Assert
            Assertions.assertTrue(tables.next());
            Assertions.assertTrue(columns.containsAll(List.of("id", "created_at", "updated_at", "removed", "price", "model", "engine_type", "engine_volume", "power", "drive_type", "transmission_type", "test_drive")));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
