/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.nivoPlivanja;

import domen.NivoPlivanja;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author ICHAGIC
 */
public class UcitajNivoeSO extends ApstraktnaGenerickaOperacija {

    private List<NivoPlivanja> nivoi;
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        nivoi = broker.getAll(new NivoPlivanja(), "");
    }

    public List<NivoPlivanja> getNivoi() {
        return nivoi;
    }
    
}
