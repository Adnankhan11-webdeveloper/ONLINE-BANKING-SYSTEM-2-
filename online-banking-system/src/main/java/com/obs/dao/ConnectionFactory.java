package com.obs.dao;
import java.sql.*;
public final class ConnectionFactory { private static final String URL="jdbc:mysql://localhost:3306/online_banking?useSSL=false&serverTimezone=UTC"; private static final String USER="root"; private static final String PASSWORD="root";
 static{try{Class.forName("com.mysql.cj.jdbc.Driver");}catch(ClassNotFoundException e){throw new ExceptionInInitializerError(e);}} private ConnectionFactory(){}
 public static Connection getConnection() throws SQLException{return DriverManager.getConnection(URL,USER,PASSWORD);}
}
