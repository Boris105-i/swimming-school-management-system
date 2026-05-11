/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.EvidencijaKursa;
import domen.Instruktor;
import domen.NivoPlivanja;
import domen.PlanTreninga;
import domen.Sertifikat;
import domen.Ucenik;
import java.util.List;
import operacija.evidencijaKursa.AzurirajEvidencijuKursaSO;
import operacija.evidencijaKursa.KreirajPraznuEvidencijuKursaSO;
import operacija.evidencijaKursa.ZapamtiEvidencijuKursaSO;
import operacija.evidencijaKursa.UcitajEvidencijaKursaSo;
import operacija.instruktor.UcitajInstruktoreSO;
import operacija.kursevi.UcitajKurseveSO;
import operacija.login.LoginOperacija;
import operacija.nivoPlivanja.UcitajNivoeSO;
import operacija.planTreninga.UcitajPlanoveSO;
import operacija.sertifikat.UbaciSertifikatSO;
import operacija.ucenici.AzurirajUcenikaSO;
import operacija.ucenici.KreirajPraznogUcenikaSO;
import operacija.ucenici.ZapamtiUcenikaSO;
import operacija.ucenici.ObrisiUcenikaSO;
import operacija.ucenici.UcitajUcenikeSO;

/**
 *
 * @author ICHAGIC
 */
public class Controller {
    private static Controller instance;

    private Controller() {
    }

    public static Controller getInstance() {
        if(instance == null){
            instance = new Controller();
        }
        return instance;
    }

    public Instruktor login(Instruktor i) throws Exception {
        LoginOperacija operacija = new LoginOperacija();
        operacija.izvrsi(i, null);
        System.out.println("Klasa Controller: " + operacija.getInstruktor());
        return operacija.getInstruktor();
    }

    public List<Ucenik> ucitajUcenike() throws Exception {
        UcitajUcenikeSO operacija = new UcitajUcenikeSO();
        operacija.izvrsi(null, null);
        System.out.println("Klasa Controller: " + operacija.getUcenici());
        return operacija.getUcenici();
    }

    public void obrisiUcenika(Ucenik u) throws Exception {
        ObrisiUcenikaSO operacija = new ObrisiUcenikaSO();
        operacija.izvrsi(u, null);
    }
    
    public Ucenik kreirajPraznogUcenika(Ucenik u) throws Exception {
        KreirajPraznogUcenikaSO operacija = new KreirajPraznogUcenikaSO();
        operacija.izvrsi(u, null);
        return operacija.getUcenik();
    }

    public void zapamtiUcenika(Ucenik u) throws Exception {
        ZapamtiUcenikaSO operacija = new ZapamtiUcenikaSO();
        operacija.izvrsi(u, null);
    }

    public List<NivoPlivanja> ucitajNivoe() throws Exception {
        UcitajNivoeSO operacija = new UcitajNivoeSO();
        operacija.izvrsi(null, null);
        System.out.println("Klasa Controller: " + operacija.getNivoi());
        return operacija.getNivoi();
    }

    public void azurirajUcenika(Ucenik u) throws Exception {
        AzurirajUcenikaSO operacija = new AzurirajUcenikaSO();
        operacija.izvrsi(u, null);
    }

    public List<EvidencijaKursa> ucitajKurseve() throws Exception {
        UcitajKurseveSO operacija = new UcitajKurseveSO();
        operacija.izvrsi(null, null);
        System.out.println("Klasa Controller: " + operacija.getKursevi());
        return operacija.getKursevi();
    }

    public void ubaciSertifikat(Sertifikat s) throws Exception {
        UbaciSertifikatSO operacija = new UbaciSertifikatSO();
        operacija.izvrsi(s, null);
    }

    public List<Instruktor> ucitajInstruktore() throws Exception {
        UcitajInstruktoreSO operacija = new UcitajInstruktoreSO();
        operacija.izvrsi(null, null);
        System.out.println("Klasa Controller: " + operacija.getInstruktori());
        return operacija.getInstruktori();
    }

    public List<PlanTreninga> ucitajPlanove() throws Exception {
        UcitajPlanoveSO operacija = new UcitajPlanoveSO();
        operacija.izvrsi(null, null);
        System.out.println("Klasa Controller: " + operacija.getPlanovi());
        return operacija.getPlanovi();
    }

    public void zapamtiEvidencijuKursa(EvidencijaKursa ek) throws Exception {
        ZapamtiEvidencijuKursaSO operacija = new ZapamtiEvidencijuKursaSO();
        operacija.izvrsi(ek, null);
    }

    public List<EvidencijaKursa> ucitajEvidencijeKursa() throws Exception {
        UcitajEvidencijaKursaSo operacija = new UcitajEvidencijaKursaSo();
        operacija.izvrsi(new EvidencijaKursa(), null);
        return operacija.getLista();
    }


    public void azurirajEvidencijuKursa(EvidencijaKursa ek) throws Exception {
        AzurirajEvidencijuKursaSO operacija = new AzurirajEvidencijuKursaSO();
        operacija.izvrsi(ek, null);
    }

    public EvidencijaKursa kreirajPraznuEvidenciju(EvidencijaKursa ek) throws Exception {
        KreirajPraznuEvidencijuKursaSO operacija = new KreirajPraznuEvidencijuKursaSO();
        operacija.izvrsi(ek, null);
        return operacija.getEvidencija();
    }
}
