package com.obs.service;
import com.obs.dao.*; import com.obs.model.*; import java.sql.SQLException; import java.util.List;
public class AdminService {private final UserDAO users=new UserDAO();private final TransactionDAO tx=new TransactionDAO();public List<User> users()throws BankException{try{return users.all();}catch(SQLException e){throw new BankException("Unable to load users.");}}public List<Transaction> transactions()throws BankException{try{return tx.all();}catch(SQLException e){throw new BankException("Unable to load transactions.");}}}
