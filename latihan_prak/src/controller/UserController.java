/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import connection.DB_Connection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author rrama
 */
public class UserController {
    
    public User login(String username, String password){
        String sql="SELECT * FROM users WHERE username = ? AND password = ?";
        try{
            Connection conn = DB_Connection.getConn();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new User(rs.getInt("id"),rs.getString("username"),rs.getString("password"));
            }
        }catch(SQLException e){
            System.err.println("Error login :"+ e.getMessage());
        }
        return null;
    }
}
