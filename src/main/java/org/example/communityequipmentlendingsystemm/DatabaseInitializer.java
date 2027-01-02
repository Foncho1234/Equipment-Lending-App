package org.example.communityequipmentlendingsystemm;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void initializeDatabase() {
        try (Connection connection = DatabaseConnection.getConnection()) {

            System.out.println("Database initialization started.");

            String equipmentTable = """
                    CREATE TABLE IF NOT EXISTS Equipment (
                    equipment_id TEXT PRIMARY KEY,
                    name TEXT NOT NULL,
                    purchase_price REAL NOT NULL,
                    is_available INTEGER NOT NULL,
                    rental_days INTEGER NOT NULL,
                    rate REAL NOT NULL,
                    equipment_type TEXT NOT NULL
                    )
                    """;
            try (Statement statement = connection.createStatement()) {
                statement.execute(equipmentTable);
            }

            String electronicEquipmentTable = """
                    CREATE TABLE IF NOT EXISTS ElectronicEquipment (
                    equipment_id TEXT PRIMARY KEY,
                    power REAL NOT NULL,
                    warranty INTEGER NOT NULL,
                    FOREIGN KEY (equipment_id) 
                    REFERENCES Equipment(equipment_id)
                    ON DELETE CASCADE
                    )
            """;
            try (Statement statement = connection.createStatement()) {
                statement.execute(electronicEquipmentTable);
            }

            String sportsEquipmentTable = """
                    CREATE TABLE IF NOT EXISTS SportsEquipment (
                        equipment_id TEXT PRIMARY KEY,
                        sport_type TEXT NOT NULL,
                        recommended_age INTEGER NOT NULL,
                        FOREIGN KEY (equipment_id)
                            REFERENCES Equipment(equipment_id)
                            ON DELETE CASCADE
                    )
                    """;
            try (Statement statement = connection.createStatement()) {
                statement.execute(sportsEquipmentTable);
            }

            String borrowerTable = """
                    CREATE TABLE IF NOT EXISTS Borrower (
                        borrower_id TEXT PRIMARY KEY,
                        full_name TEXT NOT NULL,
                        phone_number TEXT NOT NULL,
                        street_address TEXT NOT NULL,
                        city TEXT NOT NULL,
                        province TEXT NOT NULL,
                        postal_code TEXT NOT NULL
                    )
                    """;
            try (Statement statement = connection.createStatement()) {
                statement.execute(borrowerTable);
            }

            String loanTable = """
                    CREATE TABLE IF NOT EXISTS Loan (
                        loan_id TEXT PRIMARY KEY,
                        loan_date TEXT NOT NULL,
                        due_date TEXT NOT NULL,
                        return_date TEXT,
                        status TEXT NOT NULL,
                        equipment_id TEXT NOT NULL,
                        borrower_id TEXT NOT NULL,
                    
                        FOREIGN KEY (equipment_id)
                            REFERENCES Equipment(equipment_id),
                    
                        FOREIGN KEY (borrower_id)
                            REFERENCES Borrower(borrower_id)
                    )
                    """;
            try (Statement statement = connection.createStatement()) {
                statement.execute(loanTable);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        initializeDatabase();
        System.out.println("Database tables initialized successfully!");
    }
}
