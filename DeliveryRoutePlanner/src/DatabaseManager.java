import java.sql.*;

public class DatabaseManager {
    static final String DB_URL = "jdbc:mysql://localhost:3306/DeliveryRoutePlanner";
    static final String USER = "root";
    static final String PASS = "Dhruvdk@03";

    public void insertLocation(int id, String name, float lat, float lon) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            String sql = "INSERT IGNORE INTO Locations VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.setString(2, name);
            stmt.setFloat(3, lat);
            stmt.setFloat(4, lon);
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void insertRoute(int src, int dest, int distance) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            String sql = "INSERT IGNORE INTO Routes (source_id, dest_id, distance, travel_time) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, src);
            stmt.setInt(2, dest);
            stmt.setInt(3, distance);
            stmt.setInt(4, (int) (distance * 1.5));  // Auto-compute  
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public ResultSet getLocations() throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
        Statement stmt = conn.createStatement();
        return stmt.executeQuery("SELECT * FROM Locations");
    }

    public ResultSet getRoutes() throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
        Statement stmt = conn.createStatement();
        return stmt.executeQuery("SELECT * FROM Routes");
    }
}  