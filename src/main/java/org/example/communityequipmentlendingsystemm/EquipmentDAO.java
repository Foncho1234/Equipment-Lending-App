package org.example.communityequipmentlendingsystemm;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EquipmentDAO {
    public void addEquipment(Equipment equipment) throws SQLException {

        String sql = """
            INSERT INTO Equipment
            (equipment_id, 
             name, 
             purchase_price, 
             is_available, 
             rental_days, 
             rate, 
             equipment_type)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                // Insert common equipment information
                try (PreparedStatement statement = connection.prepareStatement(sql)) {

                    statement.setString(1, equipment.getEquipmentId());
                    statement.setString(2, equipment.getName());
                    statement.setDouble(3, equipment.getPurchasePrice());
                    statement.setBoolean(4, equipment.isAvailable());
                    statement.setInt(5, equipment.getRentalDays());
                    statement.setDouble(6, equipment.getRate());
                    statement.setString(7, equipment.getType());

                    statement.executeUpdate();
                }

                // Insert electronic equipment information
                if (equipment instanceof ElectronicEquipment electronicEquipment) {

                    String sqlElectronic = """
                        INSERT INTO ElectronicEquipment
                        (equipment_id, 
                         power, 
                         warranty)
                        VALUES (?, ?, ?)
                        """;

                    try (PreparedStatement statement =
                                 connection.prepareStatement(sqlElectronic)) {

                        statement.setString(1, electronicEquipment.getEquipmentId());
                        statement.setDouble(2, electronicEquipment.getPowerRating());
                        statement.setBoolean(3, electronicEquipment.isWarranty());

                        statement.executeUpdate();
                    }

                    // Insert sports equipment information
                } else if (equipment instanceof SportsEquipment sportsEquipment) {

                    String sqlSports = """
                        INSERT INTO SportsEquipment
                        (equipment_id, 
                         sport_type, 
                         recommended_age)
                        VALUES (?, ?, ?)
                        """;

                    try (PreparedStatement statement =
                                 connection.prepareStatement(sqlSports)) {

                        statement.setString(1, sportsEquipment.getEquipmentId());
                        statement.setString(2, sportsEquipment.getSportsCategory());
                        statement.setInt(3, sportsEquipment.getRecommendedAge());

                        statement.executeUpdate();
                    }
                }

                // Commit both inserts together
                connection.commit();

            } catch (SQLException e) {

                // Undo the transaction if an insert fails
                connection.rollback();

                throw e;
            }
        }
    }

    public String generateNextEquipmentId() throws SQLException {

        String sql = """
            SELECT MAX(CAST(SUBSTR(equipment_id, 4) AS INTEGER))
            FROM Equipment
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            int highestId = resultSet.getInt(1);

            return "EQ-" + (highestId + 1);
        }
    }

    public List<Equipment> getAllEquipment()
            throws SQLException, InvalidInputException {

        String sql = """
            SELECT *
            FROM Equipment
            """;

        List<Equipment> equipmentList = new ArrayList<>();

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {

                // Retrieve common equipment properties
                String equipmentId = resultSet.getString("equipment_id");
                String name = resultSet.getString("name");
                double purchasePrice = resultSet.getDouble("purchase_price");
                boolean isAvailable = resultSet.getBoolean("is_available");
                int rentalDays = resultSet.getInt("rental_days");
                double rate = resultSet.getDouble("rate");
                String equipmentType = resultSet.getString("equipment_type");

                // Electronic Equipment
                if (equipmentType.equals("Electronic Equipment")) {

                    String electronicSql = """
                        SELECT power, warranty
                        FROM ElectronicEquipment
                        WHERE equipment_id = ?
                        """;

                    try (PreparedStatement electronicStatement =
                                 connection.prepareStatement(electronicSql)) {

                        electronicStatement.setString(1, equipmentId);

                        try (ResultSet electronicResult =
                                     electronicStatement.executeQuery()) {

                            if (electronicResult.next()) {

                                double power = electronicResult.getDouble("power");
                                boolean warranty = electronicResult.getBoolean("warranty");

                                ElectronicEquipment electronicEquipment =
                                        new ElectronicEquipment(
                                                name,
                                                purchasePrice,
                                                isAvailable,
                                                rate,
                                                rentalDays,
                                                power,
                                                warranty,
                                                equipmentId
                                        );

                                equipmentList.add(electronicEquipment);
                            }
                        }
                    }

                } else if (equipmentType.equals("Sports Equipment")) {

                    // Sports Equipment
                    String sportsSql = """
                        SELECT sport_type, recommended_age
                        FROM SportsEquipment
                        WHERE equipment_id = ?
                        """;

                    try (PreparedStatement sportsStatement =
                                 connection.prepareStatement(sportsSql)) {

                        sportsStatement.setString(1, equipmentId);

                        try (ResultSet sportsResult = sportsStatement.executeQuery()) {

                            if (sportsResult.next()) {

                                String sportType = sportsResult.getString("sport_type");
                                int recommendedAge =
                                        sportsResult.getInt("recommended_age");

                                SportsEquipment sportsEquipment =
                                        new SportsEquipment(
                                                name,
                                                purchasePrice,
                                                isAvailable,
                                                rentalDays,
                                                rate,
                                                sportType,
                                                recommendedAge,
                                                equipmentId
                                        );

                                equipmentList.add(sportsEquipment);
                            }
                        }
                    }
                }
            }
        }

        return equipmentList;
    }

    public void updateEquipment(Equipment equipment)
            throws SQLException {
        String sql = """
        UPDATE Equipment
        SET name = ?,
            purchase_price = ?,
            is_available = ?,
            rental_days = ?,
            rate = ?,
            equipment_type = ?
        WHERE equipment_id = ?
        """;
        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try{
                try (PreparedStatement statement = connection.prepareStatement(sql)) {

                    statement.setString(1, equipment.getName());
                    statement.setDouble(2, equipment.getPurchasePrice());
                    statement.setBoolean(3, equipment.isAvailable());
                    statement.setInt(4, equipment.getRentalDays());
                    statement.setDouble(5, equipment.getRate());
                    statement.setString(6, equipment.getType());
                    statement.setString(7, equipment.getEquipmentId());

                    int rowsUpdated = statement.executeUpdate();

                    if (rowsUpdated == 0) {
                        throw new SQLException("Equipment not found: "
                                + equipment.getEquipmentId());
                    }
                }
                if (equipment instanceof ElectronicEquipment electronicEquipment) {
                    String electronicSql = """
                            UPDATE ElectronicEquipment
                            SET power = ?,
                                warranty = ?
                            WHERE equipment_id = ?
                            """;
                    try (PreparedStatement electronicStatement =
                                 connection.prepareStatement(electronicSql)) {

                        electronicStatement.setDouble(1,
                                electronicEquipment.getPowerRating());

                        electronicStatement.setBoolean(2,
                                electronicEquipment.isWarranty());

                        electronicStatement.setString(3,
                                electronicEquipment.getEquipmentId());

                        int electronicRowsUpdated = electronicStatement.executeUpdate();

                        if (electronicRowsUpdated == 0) {
                            throw new SQLException("Electronic equipment details not found: "
                                    + electronicEquipment.getEquipmentId());
                        }
                    }
                } else if (equipment instanceof SportsEquipment sportsEquipment) {
                    String sportsSql = """
                            UPDATE SportsEquipment
                            SET sport_type = ?,
                                recommended_age = ?
                            WHERE equipment_id = ?
                            """;
                    try (PreparedStatement sportsStatement =
                                 connection.prepareStatement(sportsSql)) {

                        sportsStatement.setString(1,
                                sportsEquipment.getSportsCategory());

                        sportsStatement.setInt(2,
                                sportsEquipment.getRecommendedAge());

                        sportsStatement.setString(3,
                                sportsEquipment.getEquipmentId());

                        int sportsRowsUpdated = sportsStatement.executeUpdate();

                        if (sportsRowsUpdated == 0) {
                            throw new SQLException("Sports equipment details not found: "
                                    + sportsEquipment.getEquipmentId());
                        }
                    }
                }
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    public void deleteEquipment(String equipmentId)
            throws SQLException {
        String sql = """
                DELETE FROM Equipment
                WHERE equipment_id = ?
                """;
        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                try (PreparedStatement statement = connection.prepareStatement(sql)) {

                    statement.setString(1, equipmentId);

                    int rowsDeleted = statement.executeUpdate();

                    if (rowsDeleted == 0) {
                        throw new SQLException("Equipment not found: " + equipmentId);
                    }
                }

                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }
}
