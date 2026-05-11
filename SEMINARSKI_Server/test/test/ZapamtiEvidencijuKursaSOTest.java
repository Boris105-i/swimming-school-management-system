/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import domen.EvidencijaKursa;
import domen.Instruktor;
import domen.PlanTreninga;
import domen.StavkaEvidencijeKursa;
import domen.Ucenik;
import java.util.ArrayList;
import java.sql.Date;
import java.util.List;
import operacija.evidencijaKursa.KreirajPraznuEvidencijuKursaSO;
import operacija.evidencijaKursa.ZapamtiEvidencijuKursaSO;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 *
 * @author ICHAGIC
 */
public class ZapamtiEvidencijuKursaSOTest extends TestBase{
    private final KreirajPraznuEvidencijuKursaSO soKreiraj = new KreirajPraznuEvidencijuKursaSO();
    private final ZapamtiEvidencijuKursaSO soZapamti = new ZapamtiEvidencijuKursaSO();

    @Test
    public void saveSuccessTest() throws Exception {
        //Kreiraj praznu evidenciju
        EvidencijaKursa ek = new EvidencijaKursa();
        soKreiraj.izvrsi(ek, null);

        assertNotNull(ek);
        assertTrue(ek.getIdEvidencijaKursa() > 0);

        //Postavljanje povezanih objekta
        Instruktor instruktor = new Instruktor();
        instruktor.setIdInstruktor(1);

        Ucenik ucenik = new Ucenik();
        ucenik.setIdUcenik(1);

        ek.setInstruktor(instruktor);
        ek.setUcenik(ucenik);

        Date datumUpisa = Date.valueOf("2025-03-01");
        Date datumZavrsetka = Date.valueOf("2025-03-31");

        ek.setDatumUpisa(datumUpisa);
        ek.setDatumZavrsetka(datumZavrsetka);

        //Napravi stavke
        PlanTreninga plan = new PlanTreninga();
        plan.setIdPlanTreninga(1);

        StavkaEvidencijeKursa s1 = new StavkaEvidencijeKursa();
        s1.setRb(1);
        s1.setEvidencijaKursa(ek);
        s1.setDatumPrisustva(Date.valueOf("2025-03-05"));
        s1.setOcena(6);
        s1.setTrajanje(45);
        s1.setBrojTreninga(3);
        s1.setCena(300.0);
        s1.setCenaStavke(900.0);
        s1.setPlanTreninga(plan);

        StavkaEvidencijeKursa s2 = new StavkaEvidencijeKursa();
        s2.setRb(2);
        s2.setEvidencijaKursa(ek);
        s2.setDatumPrisustva(Date.valueOf("2025-03-10"));
        s2.setOcena(8);
        s2.setTrajanje(45);
        s2.setBrojTreninga(2);
        s2.setCena(300.0);
        s2.setCenaStavke(600.0);
        s2.setPlanTreninga(plan);

        List<StavkaEvidencijeKursa> stavke = new ArrayList<>();
        stavke.add(s1);
        stavke.add(s2);

        ek.setStavke(stavke);
        ek.setUkupnoTrajanje(225);
        ek.setUkupnaCena(1500.0);

        //Zapamti evidenciju
        soZapamti.izvrsi(ek, null);

        assertNotNull(ek);
        assertTrue(ek.getIdEvidencijaKursa() > 0);
        assertEquals(2, ek.getStavke().size());
        assertEquals(225, ek.getUkupnoTrajanje());
        assertEquals(1500.0, ek.getUkupnaCena(), 0.01);
    }

    @Test(expected = Exception.class)
    public void saveNullTest() throws Exception {
        soZapamti.izvrsi(null, null);
    }

    @Test(expected = Exception.class)
    public void saveWithoutStavkeTest() throws Exception {
        EvidencijaKursa ek = new EvidencijaKursa();
        soKreiraj.izvrsi(ek, null);

        Instruktor instruktor = new Instruktor();
        instruktor.setIdInstruktor(1);

        Ucenik ucenik = new Ucenik();
        ucenik.setIdUcenik(1);

        ek.setInstruktor(instruktor);
        ek.setUcenik(ucenik);
        ek.setDatumUpisa(Date.valueOf("2025-03-01"));
        ek.setDatumZavrsetka(Date.valueOf("2025-03-31"));
        ek.setStavke(new ArrayList<>());

        soZapamti.izvrsi(ek, null);
    }
}
