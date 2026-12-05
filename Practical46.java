import java.sql.*;

class Practical46 {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/XEPDB1",
                "system", "my_password");

            Statement st = con.createStatement();

            String sql = "UPDATE STUDENT SET MARKS = 97 WHERE GRNO = 01";

            int rows = st.executeUpdate(sql);

            System.out.println(rows + " Record Updated");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
