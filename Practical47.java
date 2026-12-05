import java.sql.*;

class Practical47 {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/XEPDB1",
                "system", "my_password");

            Statement st = con.createStatement();

            String sql = "DELETE FROM STUDENT WHERE GRNO = 101";

            int rows = st.executeUpdate(sql);

            System.out.println(rows + " Record Deleted");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
