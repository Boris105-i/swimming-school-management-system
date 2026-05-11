/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import cordinator.Cordinator;
import domen.EvidencijaKursa;
import domen.Instruktor;
import domen.Ucenik;
import forme.PretraziEvidencijaKursaForma;
import forme.model.ModelTabelaEvidencijaKursa;
import forme.model.ModelTabeleStavkaEvidencijeKursa;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author ICHAGIC
 */
public class PretraziEvidencijaKursaController {
    private final PretraziEvidencijaKursaForma pekf;
   
    public PretraziEvidencijaKursaController(PretraziEvidencijaKursaForma pekf) {
        this.pekf = pekf;
        addActionListeners();
    }
    
    public void osveziFormu(){
        pripremiFormu();
    }
    
    public void otvoriFormu() {
        pripremiFormu();
        pekf.setVisible(true);
    }
    
    private void pripremiFormu() {
        List<EvidencijaKursa> evidencije = Komunikacija.getInstance().ucitajEvidencijeKursa();
        pekf.getjTableEvidencija().setModel(new ModelTabelaEvidencijaKursa(evidencije));

        pekf.getjComboBoxInstruktor().removeAllItems();
        pekf.getjComboBoxInstruktor().addItem(null);
        for (Instruktor i : Komunikacija.getInstance().ucitajInstruktore()) {
            pekf.getjComboBoxInstruktor().addItem(i);
        }

        pekf.getjComboBoxUcenik().removeAllItems();
        pekf.getjComboBoxUcenik().addItem(null);
        for (Ucenik u : Komunikacija.getInstance().ucitajUcenike()) {
            pekf.getjComboBoxUcenik().addItem(u);
        }
    }

    private void addActionListeners() {
        pekf.PretraziAddActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            pretrazi(e);
        }
    });

    pekf.ResetujAddActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            resetuj(e);
        }
    });

    pekf.DetaljiAddActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                detalji(e);
            } catch (Exception ex) {
                Logger.getLogger(PretraziEvidencijaKursaController.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    });
    }
    
    private void pretrazi(ActionEvent e) {
        Instruktor instruktor = (Instruktor) pekf.getjComboBoxInstruktor().getSelectedItem();
        Ucenik ucenik = (Ucenik) pekf.getjComboBoxUcenik().getSelectedItem();

        ModelTabelaEvidencijaKursa mtek =
            (ModelTabelaEvidencijaKursa) pekf.getjTableEvidencija().getModel();

        int broj = mtek.pretrazi(instruktor, ucenik);
        
        if(broj>0){
            JOptionPane.showMessageDialog(pekf,"Sistem je našao evidencije kursa po zadatim kriterijumima","USPEH",JOptionPane.INFORMATION_MESSAGE);
        }else{
            JOptionPane.showMessageDialog(pekf,"Sistem ne može da nađe evidencije kursa po zadatim kriterijumima","GREŠKA",JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void resetuj(ActionEvent e) {
        pripremiFormu();
    }
    
    private void detalji(ActionEvent e) throws Exception {

        int red = pekf.getjTableEvidencija().getSelectedRow();

        if (red == -1) {
            JOptionPane.showMessageDialog(pekf,"Sistem ne može da nađe evidenciju kursa","GREŠKA",JOptionPane.ERROR_MESSAGE);
            return;
        }

        ModelTabelaEvidencijaKursa mtek =
            (ModelTabelaEvidencijaKursa) pekf.getjTableEvidencija().getModel();

        EvidencijaKursa ek = mtek.getLista().get(red);

        JOptionPane.showMessageDialog(pekf,"Sistem je našao evidenciju kursa","USPEH",JOptionPane.INFORMATION_MESSAGE);

        Cordinator.getInstance().dodajParam("pretraziEvidencijaController", this);
        Cordinator.getInstance().dodajParam("evidencija", ek);
        Cordinator.getInstance().otvoriDetaljeEvidencijeFormu();
    }
}