/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import controller.Controller;
import domen.EvidencijaKursa;
import domen.Instruktor;
import domen.NivoPlivanja;
import domen.PlanTreninga;
import domen.Sertifikat;
import domen.StavkaEvidencijeKursa;
import domen.Ucenik;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;

/**
 *
 * @author ICHAGIC
 */
public class ObradaKlijentskihZahteva extends Thread {
    Socket socket;
    Posiljalac posiljalac;
    Primalac primalac;
    boolean kraj = false;

    public ObradaKlijentskihZahteva(Socket socket) {
        this.socket = socket;
        posiljalac = new Posiljalac(socket);
        primalac = new Primalac(socket);
    }
    
    

    @Override
    public void run() {
        while(!kraj){
            try{
            Zahtev zahtev = (Zahtev) primalac.primi();
            Odgovor odgovor = new Odgovor();
            
            switch (zahtev.getOperacija()) {
                case LOGIN:
                    try{
                        Instruktor i = Controller.getInstance().login((Instruktor) zahtev.getParametar());
                        odgovor.setOdgovor(i);
                    }catch(Exception e){
                        odgovor.setOdgovor(e);
                    }
                    break;
                case UCITAJ_UCENIKE:
                    List<Ucenik> ucenici = Controller.getInstance().ucitajUcenike();
                    odgovor.setOdgovor(ucenici);
                    break;
                case OBRISI_UCENIKA:
                    try{
                        Ucenik u = (Ucenik)zahtev.getParametar();
                        Controller.getInstance().obrisiUcenika(u);
                        odgovor.setOdgovor(null);
                    }catch(Exception e){
                        odgovor.setOdgovor(e);
                    }
                    break;
                case KREIRAJ_PRAZNOG_UCENIKA:
                try {
                    Ucenik u = (Ucenik) zahtev.getParametar();
                    Ucenik kreirani = Controller.getInstance().kreirajPraznogUcenika(u);
                    odgovor.setOdgovor(kreirani);
                } catch (Exception e) {
                    odgovor.setOdgovor(e);
                }
                break;
                case ZAPAMTI_UCENIKA:
                    try{
                        Ucenik u = (Ucenik)zahtev.getParametar();
                        Controller.getInstance().zapamtiUcenika(u);
                        odgovor.setOdgovor(null);
                    }catch(Exception e){
                        odgovor.setOdgovor(e);
                    }
                    break;
                case UCITAJ_NIVOE:
                    List<NivoPlivanja> nivoi = Controller.getInstance().ucitajNivoe();
                    odgovor.setOdgovor(nivoi);
                    break;  
                case AZURIRAJ_UCENIKA:
                    Ucenik u1 = (Ucenik)zahtev.getParametar();
                    Controller.getInstance().azurirajUcenika(u1);
                    odgovor.setOdgovor(null);
                    break;
                case UCITAJ_KURSEVE:
                    List<EvidencijaKursa> kursevi = Controller.getInstance().ucitajKurseve();
                    odgovor.setOdgovor(kursevi);
                    break; 
                case UBACI_SERTIFIKAT:
                    try {
                        Controller.getInstance().ubaciSertifikat((Sertifikat) zahtev.getParametar());
                        odgovor.setOdgovor(true);
                    }catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case UCITAJ_INSTRUKTORE:
                    List<Instruktor> instruktori = Controller.getInstance().ucitajInstruktore();
                    odgovor.setOdgovor(instruktori);
                    break;
                case UCITAJ_PLANOVE:
                    List<PlanTreninga> planovi = Controller.getInstance().ucitajPlanove();
                    odgovor.setOdgovor(planovi);
                    break;
                case KREIRAJ_PRAZNU_EVIDENCIJU:
                    try {
                        EvidencijaKursa ek = (EvidencijaKursa) zahtev.getParametar();
                        EvidencijaKursa kreirana = Controller.getInstance().kreirajPraznuEvidenciju(ek);
                        odgovor.setOdgovor(kreirana);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case ZAPAMTI_EVIDENCIJU_KURSA:
                    try {
                        Controller.getInstance().zapamtiEvidencijuKursa((EvidencijaKursa) zahtev.getParametar());
                        odgovor.setOdgovor(null);
                    }catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case UCITAJ_EVIDENCIJU_KURSA:
                    try {
                        List<EvidencijaKursa> lista = Controller.getInstance().ucitajEvidencijeKursa();
                        odgovor.setOdgovor(lista);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case AZURIRAJ_EVIDENCIJU_KURSA:
                    try {
                        EvidencijaKursa ek = (EvidencijaKursa) zahtev.getParametar();
                        Controller.getInstance().azurirajEvidencijuKursa(ek);
                        odgovor.setOdgovor(true);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;    
                default:
                    System.out.println("GRESKA, OPERACIJA NE POSTOJI");
            }
            posiljalac.posalji(odgovor);
            }catch(Exception e){
                Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, e);
            }
        }
    }
    
    public void prekini(){
        kraj = true;
        try {
            socket.close();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        interrupt();
    }
}
