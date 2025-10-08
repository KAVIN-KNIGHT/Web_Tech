package bookstore;

import java.io.*;
import java.nio.file.*;
import java.sql.*;

public class DBInit {
    public static void main(String[] args) {
        String sqlFile = "..\\database\\bookstore.sql";
        String url = "jdbc:mysql://localhost:3306/?allowPublicKeyRetrieval=true&useSSL=false";
        String user = "root";
        String pass = "Rkavin@23";

        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            System.out.println("Connected to MySQL server, executing SQL file: " + sqlFile);
            String sql = new String(Files.readAllBytes(Paths.get(sqlFile)));
            // remove SQL single-line comments that start with --
            StringBuilder cleaned = new StringBuilder();
            for (String line : sql.split("\\r?\\n")) {
                String trimmed = line.trim();
                if (trimmed.startsWith("--"))
                    continue;
                cleaned.append(line).append("\n");
            }
            for (String stmt : cleaned.toString().split(";")) {
                stmt = stmt.trim();
                if (stmt.isEmpty())
                    continue;
                try (Statement s = conn.createStatement()) {
                    s.execute(stmt);
                }
            }
            System.out.println("Database initialization completed.");
        } catch (Exception e) {
            System.err.println("Failed to initialize DB: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
