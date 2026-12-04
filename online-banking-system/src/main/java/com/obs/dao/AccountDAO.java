package com.obs.dao;
import com.obs.model.Account; import java.math.BigDecimal; import java.sql.*; import java.util.UUID;
public class AccountDAO {
 public Account byUser(Connection c,int id)throws SQLException{String q="SELECT id,user_id,account_number,account_type,balance FROM accounts WHERE user_id=?";try(PreparedStatement p=c.prepareStatement(q)){p.setInt(1,id);try(ResultSet r=p.executeQuery()){return r.next()?map(r):null;}}}
 public Account byNumber(Connection c,String n)throws SQLException{String q="SELECT id,user_id,account_number,account_type,balance FROM accounts WHERE account_number=?";try(PreparedStatement p=c.prepareStatement(q)){p.setString(1,n);try(ResultSet r=p.executeQuery()){return r.next()?map(r):null;}}}
 public void create(Connection c,int userId,BigDecimal b)throws SQLException{String q="INSERT INTO accounts(user_id,account_number,account_type,balance) VALUES(?,?, 'SAVINGS',?)";String n="10"+UUID.randomUUID().toString().replace("-","").substring(0,8);try(PreparedStatement p=c.prepareStatement(q)){p.setInt(1,userId);p.setString(2,n);p.setBigDecimal(3,b);p.executeUpdate();}}
 public void updateBalance(Connection c,int id,BigDecimal b)throws SQLException{try(PreparedStatement p=c.prepareStatement("UPDATE accounts SET balance=? WHERE id=?")){p.setBigDecimal(1,b);p.setInt(2,id);p.executeUpdate();}}
 private Account map(ResultSet r)throws SQLException{return new Account(r.getInt("id"),r.getInt("user_id"),r.getString("account_number"),r.getString("account_type"),r.getBigDecimal("balance"));}
}
