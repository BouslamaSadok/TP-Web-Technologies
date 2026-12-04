import java.sql.*;

public class TestJDBC {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://[::1]:5432/webtp";
        String user = System.getenv("DB_USER");
String password = System.getenv("DB_PASSWORD");


        String sql = "SELECT * FROM students";

        try (
                Connection con = DriverManager.getConnection(url, user, password);
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {
            System.out.println("Connexion réussie !");
            System.out.println("Liste des étudiants :");
            System.out.println("--------------------------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String section = rs.getString("section");
                double grade = rs.getDouble("grade");

                System.out.println(
                        id + " | " + name + " | " +
                                section + " | " + grade
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
