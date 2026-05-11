/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import cordinator.Cordinator;
import domen.EvidencijaKursa;
import domen.Instruktor;
import domen.NivoPlivanja;
import domen.PlanTreninga;
import domen.Sertifikat;
import domen.Ucenik;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ICHAGIC
 */
public class Komunikacija {
    private Socket socket;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private static Komunikacija instance;

    private Komunikacija() {
    }

    public static Komunikacija getInstance() {
        if(instance == null){
            instance = new Komunikacija();
        }
        return instance;
    }
    
    public void konekcija(){
        try {
            socket = new Socket("localhost", 9000);
            posiljalac = new Posiljalac(socket);
            primalac = new Primalac(socket);
        } catch (IOException ex) {
            System.out.println("Server nije povezan");
        }
    }

    public Instruktor login(String korIme, String sifra) {
        Instruktor i = new Instruktor();
        i.setKorisnickoIme(korIme);
        i.setSifra(sifra);
        Zahtev zahtev = new Zahtev(Operacija.LOGIN, i);
        
        posiljalac.posalji(zahtev);
        
        Odgovor odg = (Odgovor) primalac.primi();
        Object payload = odg.getOdgovor();
        //i = (Instruktor) odg.getOdgovor();
        if(payload instanceof Exception){
            return null;
        }
        return (Instruktor)payload;
    }

    public List<Ucenik> ucitajUcenike() {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_UCENIKE, null);
        posiljalac.posalji(zahtev);
        List<Ucenik> ucenici = new ArrayList<>();
        
        Odgovor odg = (Odgovor) primalac.primi();
        ucenici = (List<Ucenik>) odg.getOdgovor();
        return ucenici;
    }

    public void obrisiUcenika(Ucenik u) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.OBRISI_UCENIKA, u);
        posiljalac.posalji(zahtev);
        
        Odgovor odg = (Odgovor) primalac.primi();
        if(odg.getOdgovor()==null){
            System.out.println("USPEH U BRISANJU");
        }else{
            System.out.println("GRESKA U BRISANJU");
            ((Exception)odg.getOdgovor()).printStackTrace();
            throw new Exception("GRESKA U BRISANJU");
        }
    }

    public void zapamtiUcenika(Ucenik u) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.ZAPAMTI_UCENIKA, u);
        posiljalac.posalji(zahtev);
        
        Odgovor odg = (Odgovor) primalac.primi();
        Object payload = odg.getOdgovor();

        if (payload instanceof Exception) {
            throw (Exception) payload;
        }
    }

    public List<NivoPlivanja> ucitajNivoe() {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_NIVOE, null);
        posiljalac.posalji(zahtev);
        List<NivoPlivanja> nivoi = new ArrayList<>();
        
        Odgovor odg = (Odgovor) primalac.primi();
        nivoi = (List<NivoPlivanja>) odg.getOdgovor();
        return nivoi;
    }

    public void azurirajUcenika(Ucenik u) {
        Zahtev zahtev = new Zahtev(Operacija.AZURIRAJ_UCENIKA, u);
        posiljalac.posalji(zahtev);
        
        Odgovor odg = (Odgovor) primalac.primi();
        if(odg.getOdgovor()==null){
            System.out.println("USPEH U AZURIRANJU");
            Cordinator.getInstance().osveziFormu();
        }else{
            System.out.println("GRESKA U AZURIRANJU");
        }
    }

    public List<EvidencijaKursa> ucitajKurseve() {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_KURSEVE, null);
        posiljalac.posalji(zahtev);
        List<EvidencijaKursa> kursevi = new ArrayList<>();
        
        Odgovor odg = (Odgovor) primalac.primi();
        kursevi = (List<EvidencijaKursa>) odg.getOdgovor();
        return kursevi;
    }

    public void ubaciSertifikat(Sertifikat s) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.UBACI_SERTIFIKAT, s);
        posiljalac.posalji(zahtev);
        
        Odgovor odg = (Odgovor) primalac.primi();
        Object payload = odg.getOdgovor();
        if(payload instanceof Exception){
            throw (Exception) payload;
        }
    }

    public List<Instruktor> ucitajInstruktore() {
        Zahtev z = new Zahtev(Operacija.UCITAJ_INSTRUKTORE, null);
        posiljalac.posalji(z);
        Odgovor o = (Odgovor) primalac.primi();

        Object payload = o.getOdgovor();
        if (payload instanceof Exception) throw new RuntimeException((Exception) payload);

        return (List<Instruktor>) payload;
    }

    public List<PlanTreninga> ucitajPlanove() {
        Zahtev z = new Zahtev(Operacija.UCITAJ_PLANOVE, null);
        posiljalac.posalji(z);
        Odgovor o = (Odgovor) primalac.primi();

        Object payload = o.getOdgovor();
        if (payload instanceof Exception) throw new RuntimeException((Exception) payload);

        return (List<PlanTreninga>) payload;
    }

    public void zapamtiEvidencijuKursa(EvidencijaKursa ek) throws Exception {
        Zahtev z = new Zahtev(Operacija.ZAPAMTI_EVIDENCIJU_KURSA, ek);
        posiljalac.posalji(z);

        Odgovor o = (Odgovor) primalac.primi();
        Object payload = o.getOdgovor();

        if (payload instanceof Exception) {
            throw (Exception) payload;
        }
    }

    public List<EvidencijaKursa> ucitajEvidencijeKursa() {
        Zahtev z = new Zahtev(Operacija.UCITAJ_EVIDENCIJU_KURSA,null);
        posiljalac.posalji(z);

        Odgovor o = (Odgovor) primalac.primi();
        Object payload = o.getOdgovor();

        if (payload instanceof Exception) {
            throw new RuntimeException((Exception) payload);
        }
        return (List<EvidencijaKursa>)payload;
    }

    public void azurirajEvidencijuKursa(EvidencijaKursa nova) throws Exception {
        Zahtev z = new Zahtev(Operacija.AZURIRAJ_EVIDENCIJU_KURSA, nova);
        posiljalac.posalji(z);

        Odgovor o = (Odgovor) primalac.primi();
        Object payload = o.getOdgovor();

        if (payload instanceof Exception) {
            throw (Exception) payload;
        }
    }

    public EvidencijaKursa kreirajPraznuEvidenciju(EvidencijaKursa ek) throws Exception {
        Zahtev z = new Zahtev(Operacija.KREIRAJ_PRAZNU_EVIDENCIJU, ek);
        posiljalac.posalji(z);

        Odgovor o = (Odgovor) primalac.primi();
        Object payload = o.getOdgovor();

        if (payload instanceof Exception) throw (Exception) payload;
        return (EvidencijaKursa) payload;
    }

    public Ucenik kreirajPraznogUcenika(Ucenik u) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.KREIRAJ_PRAZNOG_UCENIKA, u);
        posiljalac.posalji(zahtev);

        Odgovor odg = (Odgovor) primalac.primi();
        Object payload = odg.getOdgovor();

        if (payload instanceof Exception) {
            throw (Exception) payload;
        }
        return (Ucenik) payload;
    }  
}
