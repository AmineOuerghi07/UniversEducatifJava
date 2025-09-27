package tn.esprit.src.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    String URL ="jdbc:mysql://localhost/brogrammers";
    String USERNAME = "root";

    String PASSWORD = "";
    Connection cnx ;
    private  static DatabaseConnection instance;

    private DatabaseConnection(){

        try {
            cnx = (Connection) DriverManager.getConnection(URL,USERNAME,PASSWORD);

            System.out.println("Connected ...");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            System.out.println("____not connected____ ");

        }

    }
    public static DatabaseConnection getInstance(){
        if (instance == null)
            instance = new DatabaseConnection();

        return instance;
    }
    public Connection getCnx(){
        return cnx;
    }

}
