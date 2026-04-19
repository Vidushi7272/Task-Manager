package com.taskManager;
import java.util.Properties;
import java.io.FileInputStream;
import java.sql.*;
public class DBconnection {
    public static Connection getConnection(){
        try{
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream("db.properties");
            props.load(fis);

            String url = props.getProperty("url");
            String user = props.getProperty("user");
            String password = props.getProperty("password");

            Connection con = DriverManager.getConnection(url, user, password);
            return con;
        }
        catch(Exception e){
        e.printStackTrace();
        return null;
        }
    }
}
