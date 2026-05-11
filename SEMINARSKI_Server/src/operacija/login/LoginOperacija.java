/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.login;

import domen.Instruktor;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author ICHAGIC
 */
public class LoginOperacija extends ApstraktnaGenerickaOperacija {
    Instruktor instruktor;
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof Instruktor)){
            throw new Exception("Sistem ne moze da pronadje instruktora");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        List<Instruktor> sviInstruktori = broker.getAll((Instruktor)param, null);
        System.out.println("Klasa LoginOperacija SO: "+sviInstruktori);
        
        for (Instruktor i : sviInstruktori) {
            if(i.equals((Instruktor)param)){
                instruktor = i;
                return;
            }
        }
        instruktor = null;
    }

    public Instruktor getInstruktor() {
        return instruktor;
    }
    
}
