/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import cordinator.Cordinator;
import domen.EvidencijaKursa;
import domen.Instruktor;
import domen.PlanTreninga;
import domen.StavkaEvidencijeKursa;
import domen.Ucenik;
import forme.KreirajEvidencijaKursaForma;
import forme.model.ModelTabeleStavkaEvidencijeKursa;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author ICHAGIC
 */
public class KreirajEvidencijaKursaController {
    private final KreirajEvidencijaKursaForma kekf;
    
    private EvidencijaKursa evidencija;

    public KreirajEvidencijaKursaController(KreirajEvidencijaKursaForma kekf) {
        this.kekf = kekf;
        addActionListeners();
    }
    
    public void otvoriFormu() {
        pripremiFormu();
        kekf.setKreirajMode();
        kekf.setVisible(true);
    }
    
    public void otvoriFormuPregled() throws Exception{
        pripremiFormu();
        popuniPoljaIzSelektovane();
        kekf.sakrijPanelStavka();
        kekf.setPregledMode();
        kekf.setVisible(true);
    }
    
    public void otvoriFormuPregledSK3() throws Exception {
        pripremiFormu();
        popuniPoljaIzParametra();
        kekf.sakrijPanelStavka();
        kekf.setPregledMode();
        kekf.setVisible(true);
    }

    private void pripremiFormu() {
        kekf.getjTableStavke().setModel(new ModelTabeleStavkaEvidencijeKursa());
        kekf.getjComboBoxInstruktor().removeAllItems();
        //kekf.getjComboBoxInstruktor().addItem(null);
        List<Instruktor> instruktori = Komunikacija.getInstance().ucitajInstruktore();
        for (Instruktor i : instruktori) {
            kekf.getjComboBoxInstruktor().addItem(i);
        }
        
        kekf.getjComboBoxUcenik().removeAllItems();
        //kekf.getjComboBoxUcenik().addItem(null);
        List<Ucenik> ucenici = Komunikacija.getInstance().ucitajUcenike();
        for (Ucenik u : ucenici) {
            kekf.getjComboBoxUcenik().addItem(u);
        }
        
        kekf.getjComboBoxPlanTreninga().removeAllItems();
        //kekf.getjComboBoxPlanTreninga().addItem(null);
        List<PlanTreninga> planovi = Komunikacija.getInstance().ucitajPlanove();
        for (PlanTreninga pt : planovi) {
            kekf.getjComboBoxPlanTreninga().addItem(pt);
        }
        
        this.evidencija = null;
        //kekf.setPanelStavkaEnabled(false);
        //kekf.getBtnZapamtiEvidenciju().setEnabled(false);

        kekf.getjTextFieldUkupnoTrajanje().setText("0");
        kekf.getjTextFieldUkupnaCena().setText("0");
        
        kekf.getjButtonDodajStavku().setEnabled(false);
        kekf.getjButtonZapamtiEvidenciju().setEnabled(false);
    }

    private void addActionListeners() {
        kekf.dodajStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodajStavku(e);
            }
            private void dodajStavku(ActionEvent e) {
                EvidencijaKursa ek = (EvidencijaKursa) Cordinator.getInstance().vratiParam("evidencija");
                if (ek == null || ek.getIdEvidencijaKursa() <= 0) {
                    JOptionPane.showMessageDialog(kekf,"Sistem ne može da zapamti evidenciju kursa","GREŠKA",JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    Instruktor instruktor = (Instruktor) kekf.getjComboBoxInstruktor().getSelectedItem();
                    Ucenik ucenik = (Ucenik) kekf.getjComboBoxUcenik().getSelectedItem();
                    String sUpis = kekf.getjTextFieldDatumUpisa().getText().trim();
                    String sZavrsetak = kekf.getjTextFieldDatumZavrsetka().getText().trim();

                    PlanTreninga plan = (PlanTreninga) kekf.getjComboBoxPlanTreninga().getSelectedItem();
                    String sPrisustvo = kekf.getjTextFieldDatumPrisustva().getText().trim();
                    String sBroj = kekf.getjTextFieldBrojTreninga().getText().trim();
                    String sOcena = kekf.getjTextFieldOcena().getText().trim();

                    if (instruktor == null || ucenik == null || plan == null ||
                        sUpis.isEmpty() || sZavrsetak.isEmpty() ||
                        sPrisustvo.isEmpty() || sBroj.isEmpty() || sOcena.isEmpty()) {

                        JOptionPane.showMessageDialog(kekf,"Sistem ne može da zapamti evidenciju kursa","GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
                    sdf.setLenient(false);

                    java.util.Date du = sdf.parse(sUpis);
                    java.util.Date dz = sdf.parse(sZavrsetak);
                    java.util.Date dp = sdf.parse(sPrisustvo);

                    java.sql.Date datumUpisa = new java.sql.Date(du.getTime());
                    java.sql.Date datumZavrsetka = new java.sql.Date(dz.getTime());
                    java.sql.Date datumPrisustva = new java.sql.Date(dp.getTime());

                    if (!datumZavrsetka.after(datumUpisa)) {
                        JOptionPane.showMessageDialog(kekf,"Sistem ne može da zapamti evidenciju kursa","GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (datumPrisustva.before(datumUpisa) || datumPrisustva.after(datumZavrsetka)) {
                        JOptionPane.showMessageDialog(kekf,"Sistem ne može da zapamti evidenciju kursa","GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    int brojTreninga;
                    try {
                        brojTreninga = Integer.parseInt(sBroj);
                        if (brojTreninga < 1 || brojTreninga > 10) throw new NumberFormatException();
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(kekf,"Sistem ne može da zapamti evidenciju kursa","GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    int ocena;
                    try {
                        ocena = Integer.parseInt(sOcena);
                        if (ocena < 5 || ocena > 10) throw new NumberFormatException();
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(kekf,"Sistem ne može da zapamti evidenciju kursa","GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    double cena = plan.getCena();
                    int trajanje = plan.getNaziv().toLowerCase().contains("individual") ? 45 : 60;
                    double cenaStavke = cena * brojTreninga;

                    StavkaEvidencijeKursa s = new StavkaEvidencijeKursa();
                    s.setPlanTreninga(plan);
                    s.setDatumPrisustva(datumPrisustva);
                    s.setBrojTreninga(brojTreninga);
                    s.setOcena(ocena);
                    s.setCena(cena);
                    s.setTrajanje(trajanje);
                    s.setCenaStavke(cenaStavke);

                    ModelTabeleStavkaEvidencijeKursa mts = (ModelTabeleStavkaEvidencijeKursa) kekf.getjTableStavke().getModel();
                    mts.dodajStavku(s);

                    osveziUkupno();

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(kekf,"Sistem ne može da zapamti evidenciju kursa","GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        kekf.kreirajEvidencijuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kreirajEvidenciju(e);
            }
            private void kreirajEvidenciju(ActionEvent e) {
                try {
                    EvidencijaKursa ek = new EvidencijaKursa();

                    ek = Komunikacija.getInstance().kreirajPraznuEvidenciju(ek);

                    evidencija = ek;
                    Cordinator.getInstance().dodajParam("evidencija", ek);

                    kekf.getjButtonDodajStavku().setEnabled(true);
                    kekf.getjButtonZapamtiEvidenciju().setEnabled(true);
                    kekf.getjButton1kek().setEnabled(false);

                    JOptionPane.showMessageDialog(kekf,"Sistem je kreirao evidenciju kursa","USPEH",JOptionPane.INFORMATION_MESSAGE);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(kekf,"Sistem ne može da kreira evidenciju kursa","GREŠKA",JOptionPane.ERROR_MESSAGE);
                    kekf.getjButton1kek().setEnabled(true);
                }
            }
            
        });

        kekf.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                zapamtiEvidenciju(e);
            }
            private void zapamtiEvidenciju(ActionEvent e){
                try {
                    EvidencijaKursa ek = (EvidencijaKursa) Cordinator.getInstance().vratiParam("evidencija");
                    if (ek == null || ek.getIdEvidencijaKursa() <= 0) {
                        JOptionPane.showMessageDialog(kekf,"Sistem ne može da zapamti evidenciju kursa","GREŠKA",JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                Instruktor instruktor = (Instruktor) kekf.getjComboBoxInstruktor().getSelectedItem();
                Ucenik ucenik = (Ucenik) kekf.getjComboBoxUcenik().getSelectedItem();

                String sUpis = kekf.getjTextFieldDatumUpisa().getText().trim();
                String sZavrsetak = kekf.getjTextFieldDatumZavrsetka().getText().trim();
                
                ModelTabeleStavkaEvidencijeKursa mts = (ModelTabeleStavkaEvidencijeKursa) kekf.getjTableStavke().getModel();
                List<StavkaEvidencijeKursa> stavke = mts.getLista();


                if (instruktor == null || ucenik == null || sUpis.isEmpty() || sZavrsetak.isEmpty() || stavke.isEmpty()) {
                    JOptionPane.showMessageDialog(kekf, "Sistem ne može da zapamti evidenciju kursa", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
                sdf.setLenient(false);

                java.util.Date duUtil = sdf.parse(sUpis);
                java.util.Date dzUtil = sdf.parse(sZavrsetak);

                java.sql.Date datumUpisa = new java.sql.Date(duUtil.getTime());
                java.sql.Date datumZavrsetka = new java.sql.Date(dzUtil.getTime());

                if (!datumZavrsetka.after(datumUpisa)) {
                    JOptionPane.showMessageDialog(kekf, "Sistem ne može da zapamti evidenciju kursa", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                int ukupnoTrajanje = 0;
                double ukupnaCena = 0;
                for (StavkaEvidencijeKursa s : stavke) {
                    ukupnoTrajanje += s.getTrajanje() * s.getBrojTreninga();
                    ukupnaCena += s.getCenaStavke();
                }

                //EvidencijaKursa ek = new EvidencijaKursa();
                ek.setInstruktor(instruktor);
                ek.setUcenik(ucenik);
                ek.setDatumUpisa(datumUpisa);
                ek.setDatumZavrsetka(datumZavrsetka);
                ek.setUkupnoTrajanje(ukupnoTrajanje);
                ek.setUkupnaCena(ukupnaCena);
                
                for (StavkaEvidencijeKursa s : stavke) {
                    s.setEvidencijaKursa(ek);
                }
                ek.setStavke(new ArrayList<>(stavke));

                //KreirajEvidencijaKursaController.this.evidencija = ek;
                //Cordinator.getInstance().dodajParam("evidencija", ek);

                //JOptionPane.showMessageDialog(kekf, "Sistem je kreirao evidenciju kursa", "USPEH", JOptionPane.INFORMATION_MESSAGE);

                //kekf.setPanelStavkaEnabled(true);
                //kekf.getBtnZapamtiEvidenciju().setEnabled(true);
                
                Komunikacija.getInstance().zapamtiEvidencijuKursa(ek);
                JOptionPane.showMessageDialog(kekf,"Sistem je zapamtio evidenciju kursa","USPEH", JOptionPane.INFORMATION_MESSAGE);
                kekf.dispose();

                }catch (Exception ex) {
                    JOptionPane.showMessageDialog(kekf,"Sistem ne može da zapamti evidenciju kursa","GREŠKA",JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        kekf.omoguciIzmenuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                omoguciIzmenu(e);
            }
            private void omoguciIzmenu(ActionEvent e) {
                kekf.prikaziPanelStavke();
                kekf.omoguciIzmenuMode();
            }
        });

        kekf.azurirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                azuriraj(e);
            }
            private void azuriraj(ActionEvent e) {
                try {
                    EvidencijaKursa stara = (EvidencijaKursa) Cordinator.getInstance().vratiParam("evidencija");

                    Instruktor instruktor = (Instruktor) kekf.getjComboBoxInstruktor().getSelectedItem();
                    Ucenik ucenik = (Ucenik) kekf.getjComboBoxUcenik().getSelectedItem();

                    String sUpis = kekf.getjTextFieldDatumUpisa().getText().trim();
                    String sZavrsetak = kekf.getjTextFieldDatumZavrsetka().getText().trim();

                    ModelTabeleStavkaEvidencijeKursa mts = (ModelTabeleStavkaEvidencijeKursa) kekf.getjTableStavke().getModel();
                    List<StavkaEvidencijeKursa> stavke = mts.getLista();

                    if (instruktor == null || ucenik == null || sUpis.isEmpty() || sZavrsetak.isEmpty() || stavke.isEmpty()) {
                        // ovo je “kontrola unosa” (korak 10) - može i samo return bez poruke ako dokumentacija ne traži posebnu poruku
                        JOptionPane.showMessageDialog(kekf, "Sistem ne može da zapamti evidenciju kursa", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
                    sdf.setLenient(false);

                    java.sql.Date datumUpisa = new java.sql.Date(sdf.parse(sUpis).getTime());
                    java.sql.Date datumZavrsetka = new java.sql.Date(sdf.parse(sZavrsetak).getTime());

                    if (!datumZavrsetka.after(datumUpisa)) {
                        JOptionPane.showMessageDialog(kekf, "Sistem ne može da zapamti evidenciju kursa", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // totals iz stavki
                    int ukupnoTrajanje = 0;
                    double ukupnaCena = 0;
                    for (StavkaEvidencijeKursa s : stavke) {
                        ukupnoTrajanje += s.getTrajanje() * s.getBrojTreninga();
                        ukupnaCena += s.getCenaStavke();
                    }

                    EvidencijaKursa nova = new EvidencijaKursa();
                    nova.setIdEvidencijaKursa(stara.getIdEvidencijaKursa());
                    nova.setInstruktor(instruktor);
                    nova.setUcenik(ucenik);
                    nova.setDatumUpisa(datumUpisa);
                    nova.setDatumZavrsetka(datumZavrsetka);
                    nova.setUkupnoTrajanje(ukupnoTrajanje);
                    nova.setUkupnaCena(ukupnaCena);

                    // poveži stavke sa evidencijom (id je već poznat)
                    for (StavkaEvidencijeKursa s : stavke) {
                        s.setEvidencijaKursa(nova);
                    }
                    nova.setStavke(new ArrayList<>(stavke));

                    Komunikacija.getInstance().azurirajEvidencijuKursa(nova);
                    Cordinator.getInstance().dodajParam("evidencija", nova);
                    PretraziEvidencijaKursaController pc =
                        (PretraziEvidencijaKursaController) Cordinator.getInstance().vratiParam("pretraziEvidencijaController");

                    if (pc != null) {
                        pc.osveziFormu();
                    }

                    JOptionPane.showMessageDialog(kekf, "Sistem je zapamtio evidenciju kursa.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    kekf.dispose();

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(kekf, "Sistem ne može da zapamti evidenciju kursa", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        kekf.addBtnIzvestajActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    EvidencijaKursa ek = (EvidencijaKursa) Cordinator.getInstance().vratiParam("evidencija");

                    if (ek == null) {
                        JOptionPane.showMessageDialog(kekf, "Sistem ne može da prikaže izveštaj", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    List<EvidencijaKursa> lista = new ArrayList<>();
                    lista.add(ek);

                    Map<String, Object> params = new HashMap<>();
                    
                    //System.out.println("Broj stavki: " + ek.getStavke().size());
                    
                    String ucenik = ek.getUcenik().getIme() + " " + ek.getUcenik().getPrezime();
                    String instruktor = ek.getInstruktor().getIme() + " " + ek.getInstruktor().getPrezime();
                    
                    params.put("imePrezimeUcenika", ucenik);
                    params.put("imePrezimeInstruktora", instruktor);
                    
                    JasperReport subreport = (JasperReport) JRLoader.loadObjectFromFile("src/report/StavkaEvidencijeKursa.jasper");
                    params.put("SUBREPORT_OBJ", subreport);
                    
                    /*System.out.println("Broj stavki u evidenciji: " + ek.getStavke().size());
                    for (StavkaEvidencijeKursa s : ek.getStavke()) {
                        System.out.println(s.getRb() + " " + s.getDatumPrisustva() + " " + s.getCenaStavke());
                    }*/

                    JasperPrint jprint = JasperFillManager.fillReport("src/report/IzvestajEvidencijaKursaa.jasper",params,new JRBeanCollectionDataSource(lista));
                    
                    JasperViewer viewer = new JasperViewer(jprint, false);
                    viewer.setVisible(true);

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(kekf, "Sistem ne može da prikaže izveštaj", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
 
    private void osveziUkupno() {
        ModelTabeleStavkaEvidencijeKursa mts = (ModelTabeleStavkaEvidencijeKursa) kekf.getjTableStavke().getModel();
        int ukupnoTrajanje = 0;
        double ukupnaCena = 0;

        for (StavkaEvidencijeKursa s : mts.getLista()) {
            ukupnoTrajanje += s.getTrajanje() * s.getBrojTreninga();
            ukupnaCena += s.getCenaStavke();
        }

        kekf.getjTextFieldUkupnoTrajanje().setText(String.valueOf(ukupnoTrajanje));
        kekf.getjTextFieldUkupnaCena().setText(String.valueOf(ukupnaCena));
    }

    private void popuniPoljaIzSelektovane() throws Exception{
        EvidencijaKursa ek = (EvidencijaKursa) Cordinator.getInstance().vratiParam("evidencija");

        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

        kekf.getjComboBoxInstruktor().setSelectedItem(ek.getInstruktor());
        kekf.getjComboBoxUcenik().setSelectedItem(ek.getUcenik());

        kekf.getjTextFieldDatumUpisa().setText(sdf.format(ek.getDatumUpisa()));
        kekf.getjTextFieldDatumZavrsetka().setText(sdf.format(ek.getDatumZavrsetka()));

        kekf.getjTextFieldUkupnoTrajanje().setText(String.valueOf(ek.getUkupnoTrajanje()));
        kekf.getjTextFieldUkupnaCena().setText(String.valueOf(ek.getUkupnaCena()));

        kekf.getjTableStavke().setModel(
        new ModelTabeleStavkaEvidencijeKursa(new ArrayList<>(ek.getStavke())));
    }

    private void popuniPoljaIzParametra() throws Exception {
         EvidencijaKursa ek = (EvidencijaKursa) Cordinator.getInstance().vratiParam("evidencija");
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

        kekf.getjComboBoxInstruktor().setSelectedItem(ek.getInstruktor());
        kekf.getjComboBoxUcenik().setSelectedItem(ek.getUcenik());
        kekf.getjTextFieldDatumUpisa().setText(sdf.format(ek.getDatumUpisa()));
        kekf.getjTextFieldDatumZavrsetka().setText(sdf.format(ek.getDatumZavrsetka()));
        kekf.getjTextFieldUkupnoTrajanje().setText(String.valueOf(ek.getUkupnoTrajanje()));
        kekf.getjTextFieldUkupnaCena().setText(String.valueOf(ek.getUkupnaCena()));

        kekf.getjTableStavke().setModel(
        new ModelTabeleStavkaEvidencijeKursa(new ArrayList<>(ek.getStavke())));
    }
}
