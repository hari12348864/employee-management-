package employee.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class sq {

    Connection connection;
    Statement statement;

    public sq(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employeemanagement","root","L4MGQ5ZE2038#");
            statement = connection.createStatement();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

}