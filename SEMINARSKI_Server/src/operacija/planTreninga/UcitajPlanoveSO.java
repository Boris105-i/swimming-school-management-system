/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.planTreninga;

import domen.Instruktor;
import domen.PlanTreninga;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author ICHAGIC
 */
public class UcitajPlanoveSO extends ApstraktnaGenerickaOperacija {

    private List<PlanTreninga> planovi;
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        planovi = broker.getAll(new PlanTreninga(), "");
    }

    public List<PlanTreninga> getPlanovi() {
        return planovi;
    }
    
}
