/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.ucenici;

import domen.Ucenik;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author ICHAGIC
 */
public class UcitajUcenikeSO extends ApstraktnaGenerickaOperacija {
    private List<Ucenik> ucenici;
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        String uslov = " JOIN nivoplivanja on nivoplivanja.idNivoPlivanja=ucenik.idNivoPlivanja"; 
        ucenici = broker.getAll(new Ucenik(), uslov);
    }

    public List<Ucenik> getUcenici() {
        return ucenici;
    }
    
    
}
