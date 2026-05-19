/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author rrama
 */
public class User {
    private int id;
    private String username;
    private String password;   
    
    public User(){}
    public User(int id, String username, String password){
        this.id = id;
        this.password = password;
        this.username = username;
    }
    
    public int getId(){return id;}
    public String getUsername(){return username;}
    public String getPassword(){return password;}
    
    public void setId(int id){this.id = id;}
    public void setUsername(String username){ this.username = username;}
    public void setPassword(String password){this.password = password;}
    
}


