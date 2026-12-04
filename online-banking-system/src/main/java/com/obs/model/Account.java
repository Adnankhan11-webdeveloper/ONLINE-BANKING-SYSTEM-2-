package com.obs.model;
import java.math.BigDecimal;
public class Account { private int id,userId; private String accountNumber,accountType; private BigDecimal balance;
 public Account(int id,int userId,String accountNumber,String accountType,BigDecimal balance){this.id=id;this.userId=userId;this.accountNumber=accountNumber;this.accountType=accountType;this.balance=balance;}
 public int getId(){return id;} public int getUserId(){return userId;} public String getAccountNumber(){return accountNumber;} public String getAccountType(){return accountType;} public BigDecimal getBalance(){return balance;}
}
