/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Lab Informatika
 */
public abstract class Pemilik {
    protected String nama_pemilik, nama_kucing, nomor_telepon;
    
    public Pemilik(){}
    public Pemilik(String nama_pemilik, String nama_kucing, String nomor_telepon){
        this.nama_pemilik = nama_pemilik;
        this.nama_kucing = nama_kucing;
        this.nomor_telepon = nomor_telepon;
    }
    
    public String getNama_pemilik(){
        return nama_pemilik;
    }
    public void setNama_pemilik(String nama_pemilik){
        this.nama_pemilik = nama_pemilik;
    }
    
    public String getNama_kucing(){
        return nama_kucing;
    }
    public void setNama_kucing(String nama_kucing){
        this.nama_kucing = nama_kucing;
    }
    
    public String getNomor_telepon(){
        return nomor_telepon;
    }
    public void setNomor_telepon(String nomor_telepon){
        this.nomor_telepon = nomor_telepon;
    }
    
}
