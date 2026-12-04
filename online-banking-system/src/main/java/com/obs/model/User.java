package com.obs.model;
public class User { private int id; private String username,name,email,role; private boolean active;
 public User(){} public User(int id,String username,String name,String email,String role,boolean active){this.id=id;this.username=username;this.name=name;this.email=email;this.role=role;this.active=active;}
 public int getId(){return id;} public String getUsername(){return username;} public String getName(){return name;} public String getEmail(){return email;} public String getRole(){return role;} public boolean isActive(){return active;}
}
