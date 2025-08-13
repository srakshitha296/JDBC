import java.sql.*;

public class  InsertData {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/aliens";
        String userName = "root";
        String password = "";

        int studentId = 7;
        String studentName = "Prajna";
        String query  = "insert into student values(" + studentId + ", '"+ studentName +"')";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(url, userName, password);
        Statement st = con.createStatement();
        int count = st.executeUpdate(query);
        System.out.println(count);


        st.close();
        con.close();
    }
}