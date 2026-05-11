/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cordinator;

import domen.Instruktor;
import forme.DodajUcenikaForma;
import forme.FormaMod;
import forme.GlavnaForma;
import forme.LoginForma;
import forme.KreirajEvidencijaKursaForma;
import forme.PretraziEvidencijaKursaForma;
import forme.PretraziUcenikeForma;
import forme.UbaciSertifikatForma;
import java.util.HashMap;
import java.util.Map;
import kontroler.DodajUcenikaController;
import kontroler.GlavnaFormaController;
import kontroler.LoginController;
import kontroler.KreirajEvidencijaKursaController;
import kontroler.PretraziEvidencijaKursaController;
import kontroler.PretraziUcenikaController;
import kontroler.UbaciSertifikatController;

/**
 *
 * @author ICHAGIC
 */
public class Cordinator {
    private static Cordinator instance;
    private Instruktor ulogovani;
    private LoginController loginController;
    private GlavnaFormaController glavnaFormaController;
    private PretraziUcenikaController pretraziUcenikaController;
    private DodajUcenikaController dodajUcenikController;
    private KreirajEvidencijaKursaController kekController;
    private UbaciSertifikatController ubaciSertifikatController;
    private PretraziEvidencijaKursaController pekController;
    
    private Map<String, Object> parametri;
    
    private Cordinator() {
        parametri = new HashMap<>();
    }

    public static Cordinator getInstance() {
        if(instance == null){
            instance = new Cordinator();
        }
        return instance;
    }

    public void otvoriLoginFormu() {
        loginController = new LoginController(new LoginForma());
        loginController.otvoriFormu();
    }

    public void otvoriGlavnuFormu() {
        glavnaFormaController = new GlavnaFormaController(new GlavnaForma());
        glavnaFormaController.otvoriFormu();
    }
    
    public void otvoriPretraziUcenikeForma() {
        pretraziUcenikaController = new PretraziUcenikaController(new PretraziUcenikeForma());
        pretraziUcenikaController.otvoriFormu();
    }
    
    public void otvoriDodajUcenikaForma() {
        dodajUcenikController = new DodajUcenikaController(new DodajUcenikaForma());
        dodajUcenikController.otvoriFormu(FormaMod.DODAJ);
    }
    
    public void otvoriIzmeniUcenikaFormu() {
        dodajUcenikController = new DodajUcenikaController(new DodajUcenikaForma());
        dodajUcenikController.otvoriFormu(FormaMod.IZMENI);
    }
    
    public void otvoriUbaciSertifikatFormu() {
        ubaciSertifikatController = new UbaciSertifikatController(new UbaciSertifikatForma());
        ubaciSertifikatController.otvoriFormu();
    }
    
    public void otvoriKreirajEvidencijaKursaFormu() {
        kekController = new KreirajEvidencijaKursaController(new KreirajEvidencijaKursaForma());
        kekController.otvoriFormu();
    }
    
    public void otvoriPretraziEvidencijaKursaFormu(){
        pekController = new PretraziEvidencijaKursaController(new PretraziEvidencijaKursaForma());
        pekController.otvoriFormu();
    }
    
    public void otvoriDetaljeEvidencijeFormu() throws Exception {
        kekController = new KreirajEvidencijaKursaController(new KreirajEvidencijaKursaForma());
        kekController.otvoriFormuPregled(); 
    }

    public Instruktor getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Instruktor ulogovani) {
        this.ulogovani = ulogovani;
    }
    
    public void dodajParam(String s, Object o){
        parametri.put(s,o);
    }
    
    public Object vratiParam(String s){
        return parametri.get(s);
    }

    public void osveziFormu() {
        pretraziUcenikaController.osveziFormu();
    }

}
