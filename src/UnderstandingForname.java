//forName is a method used to load the class

import java.sql.DriverManager;

public class UnderstandingForname {

    public static void main (String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        // DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
    }
    
}
