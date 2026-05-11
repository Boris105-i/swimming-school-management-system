/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.sertifikat;

import domen.Sertifikat;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author ICHAGIC
 */
public class UbaciSertifikatSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Sertifikat)) {
            throw new Exception("Neispravan parametar");
        }
        Sertifikat s = (Sertifikat) param;
        if (s.getNaziv() == null || s.getNaziv().trim().isEmpty()
                || s.getInstitucija() == null || s.getInstitucija().trim().isEmpty()) {
            throw new Exception("Naziv i institucija su obavezni");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((Sertifikat)param);
    }
    
}
