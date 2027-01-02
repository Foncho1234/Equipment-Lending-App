package org.example.communityequipmentlendingsystemm;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:data/community_equipment.db";

    public static Connection getConnection() throws SQLException {
        File directory = new File("data");

        if (!directory.exists()) {
            directory.mkdirs();
        }

        Connection connection = DriverManager.getConnection(URL);

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }

        return connection;
    }
}
