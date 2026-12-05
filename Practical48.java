import java.sql.*;

class Practical48 {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/XEPDB1",
                "system", "my_password");

            String sql = "INSERT INTO STUDENT VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 102);
            ps.setString(2, "sita");
            ps.setInt(3, 90);

            int rows = ps.executeUpdate();

            System.out.println(rows + " Record Inserted");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}