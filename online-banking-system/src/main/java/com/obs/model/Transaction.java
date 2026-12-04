package com.obs.model;
import java.math.BigDecimal; import java.time.LocalDateTime;
public class Transaction { private long id; private String fromAccount,toAccount,type,status,description; private BigDecimal amount; private LocalDateTime createdAt;
 public Transaction(long id,String fromAccount,String toAccount,BigDecimal amount,String type,String status,String description,LocalDateTime createdAt){this.id=id;this.fromAccount=fromAccount;this.toAccount=toAccount;this.amount=amount;this.type=type;this.status=status;this.description=description;this.createdAt=createdAt;}
 public long getId(){return id;} public String getFromAccount(){return fromAccount;} public String getToAccount(){return toAccount;} public BigDecimal getAmount(){return amount;} public String getType(){return type;} public String getStatus(){return status;} public String getDescription(){return description;} public LocalDateTime getCreatedAt(){return createdAt;}
}
