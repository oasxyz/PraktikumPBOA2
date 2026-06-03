import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class MySQLPersonDAO implements PersonDAO {

    private Connection conn;

    public MySQLPersonDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/pbo",
                "root",
                ""
            );

            System.out.println("Koneksi berhasil");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @Override
    public void savePerson(Person p) {
        try {
            String query = "INSERT INTO person(name) VALUES(?)";

            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, p.getName());

            stmt.executeUpdate();

            System.out.println("Data berhasil disimpan");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}