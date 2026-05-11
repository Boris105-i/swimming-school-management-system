/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import domen.Sertifikat;
import forme.UbaciSertifikatForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;


/**
 *
 * @author ICHAGIC
 */
public class UbaciSertifikatController {
    private final UbaciSertifikatForma usf;

    public UbaciSertifikatController(UbaciSertifikatForma usf) {
        this.usf = usf;
        addActionListener();
    }
    
    public void otvoriFormu() {
        usf.setVisible(true);
    }

    private void addActionListener() {
        usf.addBtnUbaciActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ubaci(e);
            }
            
            private void ubaci(ActionEvent e) {
                String naziv = usf.getjTextFieldNaziv().getText().trim();
                String institucija = usf.getjTextFieldInstitucija().getText().trim();
                if (naziv.isEmpty() || institucija.isEmpty()) {
                    JOptionPane.showMessageDialog(usf, "Sistem ne može da zapamti sertifikat", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Sertifikat s = new Sertifikat(-1, naziv, institucija);
                
                try{
                    Komunikacija.getInstance().ubaciSertifikat(s);
                    JOptionPane.showMessageDialog(usf, "Sistem je zapamtio sertifikat", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    usf.dispose();
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(usf, "Sistem ne može da zapamti sertifikat", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
    
}
