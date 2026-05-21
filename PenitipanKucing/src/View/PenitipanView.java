/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Model.Kucing;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;


public class PenitipanView extends JFrame{
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField[] fields = new JTextField[5];
    private JButton btnTambah, btnUpdate, btnDelete, btnClear;
    
    public PenitipanView(){
        setTitle("CattyCAre - Aplikasi Penitipan Kucing");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15,15));
        setSize(950, 600);
        setLocationRelativeTo(null);
        
        tableModel = new DefaultTableModel(new String[]{"Nama Pemilik","Nama Kucing", "Nomor Telepon", "Lama Penitipan", "Biaya"}, 0){
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 10));
        leftPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        add(leftPanel, BorderLayout.CENTER);
        
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets =  new Insets(8,8,8,8);
        gbc.fill  = GridBagConstraints.HORIZONTAL;
        
        String[] labels = {"Nama Pemilik","Nama Kucing", "Nomor Telepon", "Lama Penitipan"};
        for(int  i = 0; i < labels.length; i++){
            gbc.gridy = i;
            gbc.gridx = 0;
            gbc.weightx = 0.3;
            rightPanel.add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1;
            gbc.weightx = 0.7;
            rightPanel.add(fields[i] = new JTextField(18), gbc);
        }
        
        JPanel btnPanel = new JPanel(new GridLayout(2,2,15,10));
        btnPanel.add(btnTambah = new JButton("Tambah"));
        btnPanel.add(btnUpdate = new JButton("Ubah"));
        btnPanel.add(btnDelete = new JButton("Hapus"));
        btnPanel.add(btnClear = new JButton("Clear"));
        
        gbc.gridy = labels.length;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(25,8,8,8);
        rightPanel.add(btnPanel, gbc);
        add(rightPanel, BorderLayout.EAST);
    }
    
    public void tampilkanData(List<Kucing> list){
        tableModel.setRowCount(0);
        list.forEach(k -> tableModel.addRow(new Object[]{
            k.getId(), k.getNama_pemilik(), k.getNama_kucing(), k.getNomor_telepon(), k.getLama_penitipan(), k.getBiaya()
        }));
    }
    
//    public Kucing getDataFromForm(){
//        try {
//            String np = fields[0].getText().trim(), nk = fields[1].getText().trim();
//            if (np.isEmpty() || nk.isEmpty()) throw new Exception("ISI WOY");
//            
//            Integer lama_peniti
//        } catch (Exception e) {
//          
//        };
//    }
    
    public void isiForm(Kucing k){
        if (k == null) return ;
        String[] vals = {k.getNama_pemilik(), k.getNama_kucing(), k.getNomor_telepon(), String.valueOf(k.getLama_penitipan())};
        for (int i = 0; i < fields.length; i++){
            fields[i].setText(vals[i]);
        }
    }
    
    public void resetForm(){
        for (JTextField f : fields) f.setText("");
    }
    public int getSelectedId() {
        int r = table.getSelectedRow();
        return (r >= 0) ? (int) tableModel.getValueAt(r, 0) : -1;
    }
    
    public JButton getBtnTambah(){
        return btnTambah;
    }
    public JButton getBtnUpdate(){
        return btnUpdate;
    }
    public JButton getBtnDelete(){
        return btnDelete;
    }
    public JButton getBtnClear(){
        return btnClear;
    }
    public JTable getTable(){
        return table;
    }

    public void showMassage(String gaga) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
