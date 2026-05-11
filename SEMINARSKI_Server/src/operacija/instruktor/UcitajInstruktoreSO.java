/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.instruktor;

import domen.Instruktor;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author ICHAGIC
 */
public class UcitajInstruktoreSO extends ApstraktnaGenerickaOperacija {

    private List<Instruktor> instruktori;
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        instruktori = broker.getAll(new Instruktor(), "");
    }

    public List<Instruktor> getInstruktori() {
        return instruktori;
    }
    
}
