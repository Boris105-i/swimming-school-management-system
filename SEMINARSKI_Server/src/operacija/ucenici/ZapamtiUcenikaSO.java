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
public class ZapamtiUcenikaSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Ucenik)) {
            throw new Exception("Sistem ne može da zapamti učenika");
        }

        Ucenik u = (Ucenik) param;

        if (u.getIdUcenik() <= 0 ||
            u.getIme() == null || u.getIme().trim().isEmpty() ||
            u.getPrezime() == null || u.getPrezime().trim().isEmpty() ||
            u.getEmail() == null || !u.getEmail().contains("@") ||
            u.getNivoPlivanja() == null) {
            throw new Exception("Sistem ne može da zapamti učenika");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.edit((Ucenik) param);
    }
    
}
