package rm.vehicleservice.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
	private DatabaseConnection() {
	}

    private static final String URL = "jdbc:mysql://localhost:3306/vehicle_service_db";

    public static Connection getDBConnection() throws SQLException {
        return DriverManager.getConnection(URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD);
    }
}