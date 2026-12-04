import java.sql.*;

public class TestCRUD {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://[::1]:5432/webtp";
        String user = System.getenv("DB_USER");
String password = System.getenv("DB_PASSWORD");


        try (Connection con =
                     DriverManager.getConnection(url, user, password)) {

            // INSERT : ajouter un étudiant
            String insertSQL =
                    "INSERT INTO students(name, section, grade) VALUES (?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(insertSQL)) {
                ps.setString(1, "Mohamed sadok");
                ps.setString(2, "GL");
                ps.setDouble(3, 16.5);

                int rows = ps.executeUpdate();
                System.out.println("INSERT : " + rows + " ligne(s) ajoutée(s).");
            }

            // UPDATE : modifier la note de Mohamed
            String updateSQL =
                    "UPDATE students SET grade = ? WHERE name = ?";

            try (PreparedStatement ps = con.prepareStatement(updateSQL)) {
                ps.setDouble(1, 18.0);
                ps.setString(2, "Mohamed");

                int rows = ps.executeUpdate();
                System.out.println("UPDATE : " + rows + " ligne(s) modifiée(s).");
            }

            // DELETE : supprimer Mohamed
            String deleteSQL =
                    "DELETE FROM students WHERE name = ?";

            try (PreparedStatement ps = con.prepareStatement(deleteSQL)) {
                ps.setString(1, "Mohamed");

                int rows = ps.executeUpdate();
                System.out.println("DELETE : " + rows + " ligne(s) supprimée(s).");
            }

            // Vérification finale
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM students")) {

                System.out.println("\nContenu final de students :");

                while (rs.next()) {
                    System.out.println(
                            rs.getInt("id") + " | " +
                                    rs.getString("name") + " | " +
                                    rs.getString("section") + " | " +
                                    rs.getDouble("grade")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
