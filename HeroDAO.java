import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class HeroDAO {

    private Connection conn;

    public HeroDAO() {
        conn = DatabaseConnection.getConnection();
    }

    // CREATE
    public void tambahHero(String nama, int level) {
        try {
            String sql = "INSERT INTO hero(nama, level) VALUES (?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setInt(2, level);

            ps.executeUpdate();

            System.out.println("Hero berhasil ditambahkan");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public void tampilkanHero() {
        try {
            String sql = "SELECT * FROM hero";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | "
                        + rs.getString("nama") + " | "
                        + rs.getInt("level"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateLevel(int id, int levelBaru) {
        try {
            // SQL untuk mengubah level hero berdasarkan ID
            String sql = "UPDATE hero SET level=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, levelBaru);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Level hero berhasil diupdate");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void hapusHero(int id) {
        try {
            // SQL untuk menghapus hero berdasarkan ID
            String sql = "DELETE FROM hero WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Hero berhasil dihapus");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}