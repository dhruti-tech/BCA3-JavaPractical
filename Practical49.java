import java.sql.*;

class Practical49 {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/XEPDB1",
                "system", "my_password");

            String sql = "SELECT * FROM STUDENT WHERE GRNO >= ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 0);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("GRNO: " + rs.getInt("GRNO"));
                System.out.println("Name: " + rs.getString("NAME"));
                System.out.println("Marks: " + rs.getInt("MARKS"));
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
