package com.obs.dao;
import com.obs.model.User; import java.sql.*; import java.util.*;
public class UserDAO {
 public User findByCredentials(String u,String h)throws SQLException{String q="SELECT id,username,name,email,role,active FROM users WHERE username=? AND password_hash=? AND active=TRUE";try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setString(1,u);p.setString(2,h);try(ResultSet r=p.executeQuery()){return r.next()?map(r):null;}}}
 public User findByUsername(String u)throws SQLException{String q="SELECT id,username,name,email,role,active FROM users WHERE username=?";try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setString(1,u);try(ResultSet r=p.executeQuery()){return r.next()?map(r):null;}}}
 public int create(Connection c,String u,String h,String n,String e)throws SQLException{String q="INSERT INTO users(username,password_hash,name,email) VALUES(?,?,?,?)";try(PreparedStatement p=c.prepareStatement(q,Statement.RETURN_GENERATED_KEYS)){p.setString(1,u);p.setString(2,h);p.setString(3,n);p.setString(4,e);p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){if(!r.next())throw new SQLException("No generated id");return r.getInt(1);}}}
 public List<User> all()throws SQLException{List<User>x=new ArrayList<>();String q="SELECT id,username,name,email,role,active FROM users ORDER BY id";try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement(q);ResultSet r=p.executeQuery()){while(r.next())x.add(map(r));}return x;}
 private User map(ResultSet r)throws SQLException{return new User(r.getInt("id"),r.getString("username"),r.getString("name"),r.getString("email"),r.getString("role"),r.getBoolean("active"));}
}
