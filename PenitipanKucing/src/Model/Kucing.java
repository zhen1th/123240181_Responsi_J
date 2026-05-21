/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Lab Informatika
 */
public class Kucing extends Pemilik implements Pentotalan {
    private int id;
    private int lama_penitipan, biaya;
    
    public Kucing(){}
    public Kucing(int id, String nama_pemilik, String nama_kucing, String nomor_telepon, int lama_penitipan){
        super(nama_pemilik, nama_kucing, nomor_telepon);
        this.id = id;
        this.lama_penitipan = lama_penitipan;
        this.biaya = hitungBiaya();
    }
    
    @Override
    public int hitungBiaya(){ 
        if (lama_penitipan <= 2){
            return lama_penitipan * 40000;
        } else{
            return 80000 + ((lama_penitipan-2)*30000);
        }
    }
    
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    
    public int getLama_penitipan(){
        return lama_penitipan;
    }
    public void setLama_penitipan(int lama_penitipan){
        this.lama_penitipan = lama_penitipan;
    }
    
    public int getBiaya(){
        return biaya;
    }
    public void setBiaya(int Biaya){
        this.biaya = biaya;
    }
 
    
}
