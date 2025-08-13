import java.sql.*;

public class DAO {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        dao.connection();

        Student s1 = dao.getStudent(1);
        System.out.println(s1.studentname);

        Student s = new Student();
        s.studentId=14;
        s.studentname="Jaadu";
        dao.addStudent(s);

        dao.removeStudent(12);
    }

}
