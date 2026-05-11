/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import cordinator.Cordinator;
import domen.NivoPlivanja;
import domen.Ucenik;
import forme.PretraziUcenikeForma;
import forme.model.ModelTabeleUcenici;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author ICHAGIC
 */
public class PretraziUcenikaController {
    private final PretraziUcenikeForma puf;

    public PretraziUcenikaController(PretraziUcenikeForma puf) {
        this.puf = puf;
        addActionListeners();
    }

    private void addActionListeners() {
         puf.addBtnDetaljiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = puf.getjTableUcenici().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(puf, "Sistem ne može da nađe učenika", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }else{
                    ModelTabeleUcenici mtu = (ModelTabeleUcenici) puf.getjTableUcenici().getModel();
                    Ucenik u = mtu.getLista().get(red);
                    JOptionPane.showMessageDialog(puf, "Sistem je našao učenika.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    Cordinator.getInstance().dodajParam("ucenik", u);
                    Cordinator.getInstance().otvoriIzmeniUcenikaFormu();
                }
            }
        });
         puf.addBtnPretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime = puf.getjTextFieldIme().getText().trim();
                String prezime = puf.getjTextFieldPrezime().getText().trim();
                String email = puf.getjTextFieldEmail().getText().trim();
                NivoPlivanja nivopl =(NivoPlivanja) puf.getjComboBoxNivoPlivanja().getSelectedItem();
                
                ModelTabeleUcenici mtu = (ModelTabeleUcenici) puf.getjTableUcenici().getModel();
                mtu.pretrazi(ime,prezime,email,nivopl);
                if (mtu.getLista().isEmpty()) {
                    JOptionPane.showMessageDialog(puf, "Sistem ne može da nađe učenike po zadatim kriterijumima.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(puf, "Sistem je našao učenike po zadatim kriterijumima.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
         puf.addBtnResetujActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
    }

    public void otvoriFormu() {
        pripremiFormu();
        puf.setVisible(true);
        Cordinator.getInstance().dodajParam("pretraziController", this);
    }

    private void pripremiFormu() {
        List<Ucenik> ucenici = Komunikacija.getInstance().ucitajUcenike();
        ModelTabeleUcenici mtu = new ModelTabeleUcenici(ucenici);
        puf.getjTableUcenici().setModel(mtu);
        
        puf.getjComboBoxNivoPlivanja().removeAllItems();
        puf.getjComboBoxNivoPlivanja().addItem(null);
        List<NivoPlivanja> nivoi = Komunikacija.getInstance().ucitajNivoe();
        for (NivoPlivanja np : nivoi) {
            puf.getjComboBoxNivoPlivanja().addItem(np);
        }
    }

    public void osveziFormu() {
        pripremiFormu();
    }
}
