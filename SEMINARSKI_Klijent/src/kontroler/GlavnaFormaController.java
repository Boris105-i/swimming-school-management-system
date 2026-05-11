/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import cordinator.Cordinator;
import domen.Instruktor;
import forme.GlavnaForma;

/**
 *
 * @author ICHAGIC
 */
public class GlavnaFormaController {
    private final GlavnaForma gf;

    public GlavnaFormaController(GlavnaForma gf) {
        this.gf = gf;
        addActionListeners();
    }

    private void addActionListeners() {
        //TODO
    }

    public void otvoriFormu() {
        Instruktor i = Cordinator.getInstance().getUlogovani();
        String imePrezime = i.getIme()+" "+i.getPrezime();
        gf.setVisible(true);
        gf.getjLabelUlogovani().setText(imePrezime);
    }

    
    
    
}
