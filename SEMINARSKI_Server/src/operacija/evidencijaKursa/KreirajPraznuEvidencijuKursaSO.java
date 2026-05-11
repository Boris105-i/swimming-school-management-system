/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.evidencijaKursa;

import domen.EvidencijaKursa;
import operacija.ApstraktnaGenerickaOperacija;
import repository.db.DbConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

/**
 *
 * @author ICHAGIC
 */
public class KreirajPraznuEvidencijuKursaSO extends ApstraktnaGenerickaOperacija {

    private EvidencijaKursa evidencija;

    public EvidencijaKursa getEvidencija() {
        return evidencija;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {

        if(!(param instanceof EvidencijaKursa)){
            throw new Exception("Sistem ne može da kreira evidenciju kursa");
        }

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        //throw new Exception("TEST");
        evidencija = (EvidencijaKursa) broker.add((EvidencijaKursa)param);

    }
    
}
