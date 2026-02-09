import java.sql.*;

public class SupabaseJDBCExample {
    public static void main(String[] args) {
        String host = "db.lfbhpecepyytuihapgfq.supabase.co";
        String port = "5432";
        String database = "postgres";
        String user = "postgres";
        String password = "JdbcSupabase123@";

        // Require SSL when connecting to Supabase
        String url = String.format(
            "jdbc:postgresql://%s:%s/%s?sslmode=require",
            host, port, database
        );

        // Example data to insert
        int idToInsert = 20;
        String nameToInsert = "Vanshika Sharma";

        // SQL statements
        String createTableSQL = "CREATE TABLE IF NOT EXISTS students (" +
                                "id integer PRIMARY KEY, " +
                                "name text NOT NULL)";
        String insertSQL = "INSERT INTO students (id, name) VALUES (?, ?) ON CONFLICT (id) DO NOTHING";
        String selectSQL = "SELECT id, name FROM students ORDER BY id";

        try {
            // Load driver (optional for modern JVMs, but okay to keep)
            Class.forName("org.postgresql.Driver");

            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                System.out.println("Connected to Supabase Postgres!");

                // Create table if not exists
                try (Statement stmt = conn.createStatement()) {
                    stmt.execute(createTableSQL);
                    System.out.println("Ensured students table exists.");
                }

                // Insert using PreparedStatement (prevents SQL injection)
                try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                    ps.setInt(1, idToInsert);
                    ps.setString(2, nameToInsert);

                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        System.out.println("Inserted " + rows + " row(s).");
                    } else {
                        System.out.println("No rows inserted (maybe id already exists).");
                    }
                }

                // Fetch and print rows
                try (Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(selectSQL)) {

                    System.out.println("\nCurrent students table:");
                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        System.out.printf("id=%d, name=%s%n", id, name);
                    }
                }
            }
        } catch (ClassNotFoundException e) {
            System.err.println("Postgres JDBC driver not found. Add the driver jar to classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("SQL error:");
            e.printStackTrace();
        }
    }
}



//https://lfbhpecepyytuihapgfq.supabase.co

//eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImxmYmhwZWNlcHl5dHVpaGFwZ2ZxIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjMwNDQwNzYsImV4cCI6MjA3ODYyMDA3Nn0.dZ9FJ18Ek8mB2QHzDi6O6qKzrj2bISL6yzYZBXc1Utg