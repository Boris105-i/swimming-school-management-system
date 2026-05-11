/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import cordinator.Cordinator;
import domen.Instruktor;
import forme.LoginForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author ICHAGIC
 */
public class LoginController {
    private final LoginForma lf;

    public LoginController(LoginForma lf) {
        this.lf = lf;
        addActionListeners();
    }

    private void addActionListeners() {
        lf.loginAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prijava(e);
            }

            private void prijava(ActionEvent e) {
                String korIme = lf.getjTextFieldKorIme().getText().trim();
                String sifra = String.valueOf(lf.getjPasswordField1().getPassword());
                
                if (korIme.isEmpty() || sifra.isEmpty()) {
                    JOptionPane.showMessageDialog(lf, "Morate uneti korisničko ime i šifru", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Komunikacija.getInstance().konekcija();
                Instruktor ulogovani = Komunikacija.getInstance().login(korIme, sifra);
                
                if(ulogovani == null){
                    JOptionPane.showMessageDialog(lf, "Korisničko ime i šifra nisu ispravni", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }else{
                    Cordinator.getInstance().setUlogovani(ulogovani);
                    JOptionPane.showMessageDialog(lf, "Korisničko ime i šifra su ispravni.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    try{
                        Cordinator.getInstance().otvoriGlavnuFormu();
                        lf.dispose();
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(lf, "Ne može da se otvori glavna forma i meni", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
    }

    public void otvoriFormu() {
        lf.setVisible(true);
    }
}
