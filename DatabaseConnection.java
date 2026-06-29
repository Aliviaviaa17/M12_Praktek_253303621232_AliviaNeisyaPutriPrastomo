import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static Connection conn;

    public static Connection getConnection() {

        try {
            if (conn == null || conn.isClosed()) {

                String url = "jdbc:mysql://localhost:3306/hero_db";
                String user = "root";
                String password = "";

                Class.forName("com.mysql.cj.jdbc.Driver");

                conn = DriverManager.getConnection(url, user, password);

                System.out.println("Koneksi berhasil");
            }

        } catch (Exception e) {
            System.out.println("Koneksi gagal");
            e.printStackTrace();
        }

        return conn;
    }
}