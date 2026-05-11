/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.evidencijaKursa;

import domen.ApstraktniDomenskiObjekat;
import domen.EvidencijaKursa;
import domen.StavkaEvidencijeKursa;
import operacija.ApstraktnaGenerickaOperacija;
import repository.db.DbConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.List;

/**
 *
 * @author ICHAGIC
 */
public class ZapamtiEvidencijuKursaSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof EvidencijaKursa)) {
            throw new Exception("Pogresan parametar");
        }
        EvidencijaKursa ek = (EvidencijaKursa) param;
        if (ek.getIdEvidencijaKursa() <= 0) throw new Exception("Nedostaje ID evidencije");
        if (ek.getInstruktor() == null || ek.getUcenik() == null) throw new Exception("Nedostaju veze");
        if (ek.getDatumUpisa() == null || ek.getDatumZavrsetka() == null) throw new Exception("Nedostaju datumi");
        if (!ek.getDatumZavrsetka().after(ek.getDatumUpisa())) throw new Exception("Datumi nisu validni");
        if (ek.getStavke() == null || ek.getStavke().isEmpty()) throw new Exception("Mora postojati bar jedna stavka");
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        //throw new Exception("TEST");//za alt slucaj
        EvidencijaKursa ek = (EvidencijaKursa) param;

        broker.edit(ek);

        for (StavkaEvidencijeKursa s : ek.getStavke()) {
            s.setEvidencijaKursa(ek);
            broker.add(s);
        }
    }
    
}
