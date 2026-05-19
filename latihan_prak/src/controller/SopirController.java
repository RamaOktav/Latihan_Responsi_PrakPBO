/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import connection.DB_Connection;
import model.Sopir;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rrama
 */
public class SopirController {
    public List<Sopir> getAllSopir(){
        List<Sopir> list = new ArrayList<>();
        String sql= "SELECT * FROM sopir ORDER BY id";
        try{
            Connection conn = DB_Connection.getConn();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()){
                list.add(new Sopir(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("no_sim"),
                        rs.getString("no_hp")
                ));
            }
        }catch(SQLException e){
            System.out.println("Error getALLSopir : "+ e.getMessage());
        }
        return list;
    }
    
    public List<Sopir> searchSopir(String keyword){
        List<Sopir> list = new ArrayList<>();
        String sql = "SELECT * FROM sopir WHERE nama LIKE ? OR no_sim LIKE ? ORDER BY id";
        try {
            Connection conn = DB_Connection.getConn();
            PreparedStatement ps = conn.prepareStatement(sql);
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                list.add(new Sopir(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("no_sim"),
                        rs.getString("no_hp")
                ));
            }
        }catch(SQLException e){
            System.out.println("Error getALLSopir : "+ e.getMessage());
        }
        return list;
    }
    
    public boolean tambahSopir(Sopir s){
        String sql="INSERT INTO sopir (nama, no_sim, no_hp) VALUES (?,?,?)";
        try{
            Connection conn = DB_Connection.getConn();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getNamaSopir());
            ps.setString(2, s.getNoSim());
            ps.setString(3, s.getNoHp());
            return ps.executeUpdate()>0;
        }catch(SQLException e){
            System.out.println("Error Tambah supir : "+ e.getMessage());
        }
        return false;
    } 
    
    public boolean editSopir(Sopir s){
        String sql="UPDATE sopir SET nama=?,no_sim=?, no_hp=? WHERE id=?";
        try{
            Connection conn = DB_Connection.getConn();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getNamaSopir());
            ps.setString(2, s.getNoSim());
            ps.setString(3, s.getNoHp());
            ps.setInt(4, s.getId());
            return ps.executeUpdate()>0;
        }catch(SQLException e){
            System.out.println("Error Edit supir : "+ e.getMessage());
        }
        return false;
    } 
    
    public boolean hapusSopir(int id){
        String sql = "DELETE FROM sopir Where id = ?";
        try {
            Connection conn = DB_Connection.getConn();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate()> 0;
        } catch(SQLException e){
            System.out.println("Error Hapus supir : "+ e.getMessage());
        }
        return false;
    }

}
