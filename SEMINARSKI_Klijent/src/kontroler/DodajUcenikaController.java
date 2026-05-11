/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import cordinator.Cordinator;
import domen.NivoPlivanja;
import domen.Ucenik;
import forme.DodajUcenikaForma;
import forme.FormaMod;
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
public class DodajUcenikaController {
    private final DodajUcenikaForma duf;
    private Ucenik ucenik;

    public DodajUcenikaController(DodajUcenikaForma duf) {
        this.duf = duf;
        addActionListener();
    }
    
    public void otvoriFormu(FormaMod mod){
            pripremiFormu(mod);
            duf.setVisible(true);
    }

    private void addActionListener() {
        duf.kreirajUAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kreiraj(e);
            }
            private void kreiraj(ActionEvent e) {
                try {
                    Ucenik u = new Ucenik();

                    u = Komunikacija.getInstance().kreirajPraznogUcenika(u);

                    DodajUcenikaController.this.ucenik = u;
                    Cordinator.getInstance().dodajParam("ucenik", u);

                    duf.getjButtonZapamti().setEnabled(true);
                    duf.getjButtonKreirajUcenika().setEnabled(false);

                    JOptionPane.showMessageDialog(duf,"Sistem je kreirao učenika","USPEH",JOptionPane.INFORMATION_MESSAGE);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(duf,"Sistem ne može da kreira učenika","GREŠKA",JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        duf.zapamtiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                zapamti(e);
            }

            private void zapamti(ActionEvent e) {
                Ucenik kreirani = (Ucenik) Cordinator.getInstance().vratiParam("ucenik");
                if (kreirani == null || kreirani.getIdUcenik() <= 0) {
                    JOptionPane.showMessageDialog(duf,"Sistem ne može da zapamti učenika","GREŠKA",JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String ime = duf.getjTextFieldIme().getText().trim();
                String prezime = duf.getjTextFieldPrezime().getText().trim();
                String email = duf.getjTextFieldEmail().getText().trim();
                NivoPlivanja nivopl =(NivoPlivanja) duf.getjComboBoxNivoPlivanja().getSelectedItem();
                if (ime.isEmpty() || prezime.isEmpty() || email.isEmpty() || nivopl == null) {
                    JOptionPane.showMessageDialog(duf, "Sistem ne može da zapamti učenika", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!email.contains("@")) {
                    JOptionPane.showMessageDialog(duf, "Sistem ne može da zapamti učenika", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                kreirani.setIme(ime);
                kreirani.setPrezime(prezime);
                kreirani.setEmail(email);
                kreirani.setNivoPlivanja(nivopl);
                
                try{
                    Komunikacija.getInstance().zapamtiUcenika(kreirani);
                    JOptionPane.showMessageDialog(duf, "Sistem je zapamtio učenika", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    duf.dispose();
                }catch(Exception exc){
                    JOptionPane.showMessageDialog(duf, "Sistem ne može da zapamti učenika", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        duf.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izmeni(e);
            }

            private void izmeni(ActionEvent e) {
                int id = Integer.parseInt(duf.getjTextFieldID().getText());
                String ime = duf.getjTextFieldIme().getText().trim();
                String prezime = duf.getjTextFieldPrezime().getText().trim();
                String email = duf.getjTextFieldEmail().getText().trim();
                NivoPlivanja nivopl =(NivoPlivanja) duf.getjComboBoxNivoPlivanja().getSelectedItem();
                if (ime.isEmpty() || prezime.isEmpty() || email.isEmpty() || nivopl == null || !email.contains("@")) {
                    JOptionPane.showMessageDialog(duf, "Sistem ne može da zapamti učenika", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                Ucenik u = new Ucenik(id, ime, prezime, email, nivopl);
                
                try{
                    Komunikacija.getInstance().azurirajUcenika(u);
                    JOptionPane.showMessageDialog(duf, "Sistem je zapamtio ucenika", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    duf.dispose();
                }catch(Exception exc){
                    JOptionPane.showMessageDialog(duf, "Sistem ne može da zapamti učenika", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        duf.addBtnObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Ucenik u = (Ucenik) Cordinator.getInstance().vratiParam("ucenik");
                int odgovor = JOptionPane.showConfirmDialog(duf, "Da li zaista želite da obrišete učenika?", "Potvrda brisanja", JOptionPane.YES_NO_OPTION);
                if (odgovor == JOptionPane.YES_OPTION){
                    try {
                        Komunikacija.getInstance().obrisiUcenika(u);
                        PretraziUcenikaController pc =
                        (PretraziUcenikaController) Cordinator.getInstance().vratiParam("pretraziController");
                        if (pc != null) {
                            pc.osveziFormu();
                        }
                        JOptionPane.showMessageDialog(duf, "Sistem je obrisao učenika", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                        duf.dispose();
                    } catch (Exception exc) {
                        JOptionPane.showMessageDialog(duf, "Sistem ne može da obriše učenika", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        duf.addBtnIzmeniPoljaActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setPoljaEnabled(true);
                duf.getjButtonIzmeniPolja().setEnabled(false);
            }
        });
    }
    
    private void setPoljaEnabled(boolean enabled) {
        duf.getjTextFieldIme().setEnabled(enabled);
        duf.getjTextFieldPrezime().setEnabled(enabled);
        duf.getjTextFieldEmail().setEnabled(enabled);
        duf.getjComboBoxNivoPlivanja().setEnabled(enabled);

        duf.getjTextFieldID().setEnabled(enabled);
}

    private void pripremiFormu(FormaMod mod) {
        duf.getjComboBoxNivoPlivanja().removeAllItems();
        List<NivoPlivanja> nivoi = Komunikacija.getInstance().ucitajNivoe();
        for (NivoPlivanja np : nivoi) {
            duf.getjComboBoxNivoPlivanja().addItem(np);
        }
        switch (mod) {
            case DODAJ:
                duf.getjLabel5().setVisible(false);
                duf.getjTextFieldID().setVisible(false);//da li da promenim da se ne vidi uopste kad dodajem
                duf.getjButtonKreirajUcenika().setVisible(true);
                duf.getjButtonKreirajUcenika().setEnabled(true);
                duf.getjButtonZapamti().setVisible(true);
                duf.getjButtonZapamti().setEnabled(false);
                duf.getjButtonAzuriraj().setVisible(false);
                duf.getjButtonObrisi().setVisible(false);
                duf.getjButtonIzmeniPolja().setVisible(false);
                break;
            case IZMENI:
                duf.getjLabel5().setVisible(true);
                duf.getjTextFieldID().setVisible(true);
                duf.getjButtonZapamti().setVisible(false);
                duf.getjButtonKreirajUcenika().setVisible(false);
                duf.getjButtonAzuriraj().setVisible(true);
                duf.getjButtonAzuriraj().setEnabled(true);
                
                duf.getjButtonIzmeniPolja().setVisible(true);
                duf.getjButtonIzmeniPolja().setEnabled(true);
                duf.getjButtonObrisi().setVisible(true);
                duf.getjButtonObrisi().setEnabled(true);
                
                Ucenik u = (Ucenik) Cordinator.getInstance().vratiParam("ucenik");
                duf.getjTextFieldID().setText(u.getIdUcenik()+"");
                duf.getjTextFieldIme().setText(u.getIme());
                duf.getjTextFieldPrezime().setText(u.getPrezime());
                duf.getjTextFieldEmail().setText(u.getEmail());
                duf.getjComboBoxNivoPlivanja().setSelectedItem(u.getNivoPlivanja());
                
                setPoljaEnabled(false);
                break;
            default:
                throw new AssertionError();
        }
    } 
    
}
