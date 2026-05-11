/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.ucenici;

import domen.Ucenik;
import operacija.ApstraktnaGenerickaOperacija;
import repository.db.DbConnectionFactory;
import java.sql.Connection;
import java.sql.*;

/**
 *
 * @author ICHAGIC
 */
public class KreirajPraznogUcenikaSO extends ApstraktnaGenerickaOperacija {

    private Ucenik ucenik;

    public Ucenik getUcenik() {
        return ucenik;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {

        if(!(param instanceof Ucenik)){
            throw new Exception("Sistem ne može da kreira učenika");
        }

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        //throw new Exception("TEST");
        ucenik = (Ucenik) broker.add((Ucenik)param);

    }
    
}
