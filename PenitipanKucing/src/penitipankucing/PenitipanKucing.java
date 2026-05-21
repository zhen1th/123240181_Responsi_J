/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package penitipankucing;

import Controller.PenitipanController;
import View.PenitipanView;
import javax.swing.SwingUtilities;
import Model.Connector;
import java.sql.SQLException;

public class PenitipanKucing {


    public static void main(String[] args) throws SQLException {
        Connector.getConnection();
        SwingUtilities.invokeLater(() -> {
            PenitipanView view = new PenitipanView();
            view.setVisible(true);
        });
    }
    
}
