import java.sql.*;

class Practical45 {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/XEPDB1",
                "system", "my_password");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM STUDENT");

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
