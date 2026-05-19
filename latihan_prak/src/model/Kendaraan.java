/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author rrama
 */
public class Kendaraan {
    private int id;
    private String plat_nomor;
    private String jenis;   
    private String merk;
    
    public Kendaraan(){}
    public Kendaraan (int id, String plat_nomor, String jenis, String merk){
        this.id = id;
        this.plat_nomor = plat_nomor;
        this.jenis = jenis;
        this.merk = merk;
    }
    
   public Kendaraan (String plat_nomor, String jenis, String merk){
        
        this.plat_nomor = plat_nomor;
        this.jenis = jenis;
        this.merk = merk;
    }
    public int getId(){return id;}
    public String getNoPlat(){return plat_nomor;}
    public String getJenis(){return jenis;}
    public String getMerk(){return merk;}
    
    public void setId(int id){this.id = id;}
    public void setNoPlat(String nama){ this.plat_nomor = plat_nomor;}
    public void setJenis(String jenis){this.jenis = jenis;}
    public void setMerk(String merk){this.merk = merk;}
    
}
