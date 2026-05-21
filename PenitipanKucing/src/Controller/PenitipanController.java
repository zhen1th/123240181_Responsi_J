/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Kucing;
import Model.Connector;
import View.PenitipanView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

public class PenitipanController {
    private PenitipanView view;
    private KucingDAOlmpl dao = new KucingDAOlmpl();
    
    public PenitipanController(PenitipanView view){
        this.view = view;
        loadData();
        attachListeners();
    }

    private void loadData() {
        try {
            view.tampilkanData(dao.getAllBuku());
        } catch (Exception e) {
            view.showMassage("gagal" + e);
    }

       
    }

    private void attachListeners() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
