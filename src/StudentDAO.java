import java.sql.*;

class StudentDAO {
    Connection con;

    public void connection() {
        try {
            String url = "jdbc:mysql://localhost:3306/aliens";
            String uname = "root";
            String pword = "";

            Class.forName("com.mysql.cj.jdbc.Driver");
            this.con = DriverManager.getConnection(url, uname, pword);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public Student getStudent(int studentId) {
        try {
            this.connection();
            String query = "select userName from student where userId = " + studentId;

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            rs.next();
            String name = rs.getString("userName");

            Student s = new Student();
            s.studentId = studentId;
            s.studentname = name;
            st.close();
            con.close();
            return s;
        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }

    public void addStudent(Student s) {
        try {
            this.connection();
            String query = "insert into student values(?,?)";
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, s.studentId);
            st.setString(2, s.studentname);
            int count = st.executeUpdate();
            System.out.println(count);
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}