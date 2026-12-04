package com.obs.service;
import com.obs.dao.*; import com.obs.model.User; import com.obs.util.PasswordUtil; import java.math.BigDecimal; import java.sql.*;
public class AuthService {private final UserDAO users=new UserDAO();private final AccountDAO accounts=new AccountDAO();
 public User login(String u,String p)throws BankException{try{User x=users.findByCredentials(u,PasswordUtil.sha256(p));if(x==null)throw new BankException("Invalid username or password.");return x;}catch(SQLException e){throw new BankException("Database error during login.");}}
 public void register(String u,String p,String n,String e)throws BankException{if(u==null||u.isBlank()||p==null||p.length()<6||n==null||n.isBlank()||e==null||!e.contains("@"))throw new BankException("Enter valid registration details.");try(Connection c=ConnectionFactory.getConnection()){if(users.findByUsername(u)!=null)throw new BankException("Username already exists.");c.setAutoCommit(false);int id=users.create(c,u,PasswordUtil.sha256(p),n,e);accounts.create(c,id,BigDecimal.ZERO);c.commit();}catch(SQLException x){throw new BankException("Registration failed.");}}
}
