/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import connection.DB_Connection;
import model.Kendaraan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rrama
 */
public class KendaraanController {
    public List<Kendaraan> getAllKendaraan(){
        List<Kendaraan> list = new ArrayList<>();
        String sql= "SELECT * FROM kendaraan ORDER BY id";
        try{
            Connection conn = DB_Connection.getConn();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()){
                list.add(new Kendaraan(
                        rs.getInt("id"),
                        rs.getString("plat_nomor"),
                        rs.getString("jenis"),
                        rs.getString("merk")
                ));
            }
        }catch(SQLException e){
            System.out.println("Error getALL Kendaraan : "+ e.getMessage());
        }
        return list;
    }
    
    public List<Kendaraan> searchKendaraan(String keyword){
        List<Kendaraan> list = new ArrayList<>();
        String sql = "SELECT * FROM Kendaraan WHERE plat_nomor LIKE ? OR jenis LIKE ? OR merk LIKE ? ORDER BY id";
        try {
            Connection conn = DB_Connection.getConn();
            PreparedStatement ps = conn.prepareStatement(sql);
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                list.add(new Kendaraan(
                        rs.getInt("id"),
                        rs.getString("plat_nomor"),
                        rs.getString("jenis"),
                        rs.getString("merk")
                ));
            }
        }catch(SQLException e){
            System.out.println("Error getALLKendaraan : "+ e.getMessage());
        }
        return list;
    }
    
    public boolean tambahKendaraan(Kendaraan k){
        String sql="INSERT INTO Kendaraan (plat_nomor, jenis, merk) VALUES (?,?,?)";
        try{
            Connection conn = DB_Connection.getConn();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, k.getNoPlat());
            ps.setString(2, k.getJenis());
            ps.setString(3, k.getMerk());
            
            return ps.executeUpdate()>0;
        }catch(SQLException e){
            System.out.println("Error Tambah kendaraan : "+ e.getMessage());
        }
        return false;
    } 
    
    public boolean editKendaraan(Kendaraan k){
        String sql="UPDATE Kendaraan SET plat_nomor=?,jenis=?, merk=? WHERE id=?";
        try{
            Connection conn = DB_Connection.getConn();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, k.getNoPlat());
            ps.setString(2, k.getJenis());
            ps.setString(3, k.getMerk());
            ps.setInt(4, k.getId());
            return ps.executeUpdate()>0;
        }catch(SQLException e){
            System.out.println("Error Edit kendaraan : "+ e.getMessage());
        }
        return false;
    } 
    
    public boolean hapusKendaraan(int id){
        String sql = "DELETE FROM Kendaraan Where id = ?";
        try {
            Connection conn = DB_Connection.getConn();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate()> 0;
        } catch(SQLException e){
            System.out.println("Error Hapus kendaraan : "+ e.getMessage());
        }
        return false;
    }

}
