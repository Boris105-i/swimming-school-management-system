/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.ucenici;

import domen.Ucenik;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author ICHAGIC
 */
public class AzurirajUcenikaSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof Ucenik)){
            throw new Exception("Sistem ne moze da azurira ucenika");
        }
        Ucenik u = (Ucenik)param;
        if(u.getIme()==null || u.getPrezime()==null || u.getEmail()==null || !u.getEmail().contains("@") || u.getIdUcenik() < 0){
            throw new Exception("Sistem ne moze da azurira ucenika");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.edit((Ucenik)param);
    }
    
}
