import java.sql.*;

public class PreparedStatements {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/aliens";
        String userName = "root";
        String password = "";

        int studentId = 8;
        String studentName = "Megha";

        String query = "insert into student values(?,?)";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(url, userName, password);

        PreparedStatement st = con.prepareStatement(query);
        st.setInt(1, studentId);
        st.setString(2, studentName);

        int count = st.executeUpdate();

        System.out.println(count);

        st.close();
        con.close();
    }
}
