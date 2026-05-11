/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.ucenici;

import domen.Ucenik;
import operacija.ApstraktnaGenerickaOperacija;
import java.sql.SQLIntegrityConstraintViolationException;

/**
 *
 * @author ICHAGIC
 */
public class ObrisiUcenikaSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof Ucenik)){
            throw new Exception("Sistem ne moze da obrise ucenika");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        //throw new Exception("Test brisanje");//za poruku i alternativni scenario
        broker.delete((Ucenik)param); 
    }
    
}
