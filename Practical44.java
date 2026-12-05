import java.sql.*;

class Practical44 {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/XEPDB1",
                "system", "my_password");

            Statement st = con.createStatement();

            String sql = "INSERT INTO STUDENT VALUES (101, 'Ram', 95)";

            int rows = st.executeUpdate(sql);

            System.out.println(rows + " Record Inserted");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
