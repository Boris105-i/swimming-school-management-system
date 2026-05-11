/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.evidencijaKursa;

import domen.ApstraktniDomenskiObjekat;
import domen.EvidencijaKursa;
import domen.StavkaEvidencijeKursa;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;
import repository.db.DbConnectionFactory;

/**
 *
 * @author ICHAGIC
 */
public class AzurirajEvidencijuKursaSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof EvidencijaKursa)) {
            throw new Exception("Sistem ne može da zapamti evidenciju kursa");
        }

        EvidencijaKursa ek = (EvidencijaKursa) param;

        if (ek.getIdEvidencijaKursa() <= 0) {
            throw new Exception("Sistem ne može da zapamti evidenciju kursa");
        }

        if (ek.getInstruktor() == null || ek.getUcenik() == null) {
            throw new Exception("Sistem ne može da zapamti evidenciju kursa");
        }

        if (ek.getDatumUpisa() == null || ek.getDatumZavrsetka() == null) {
            throw new Exception("Sistem ne može da zapamti evidenciju kursa");
        }

        if (!ek.getDatumZavrsetka().after(ek.getDatumUpisa())) {
            throw new Exception("Sistem ne može da zapamti evidenciju kursa");
        }

        if (ek.getStavke() == null || ek.getStavke().isEmpty()) {
            throw new Exception("Sistem ne može da zapamti evidenciju kursa");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        //throw new Exception("TEST");
        EvidencijaKursa ek = (EvidencijaKursa) param;

        broker.edit(ek);

        List<ApstraktniDomenskiObjekat> stareAdoStavke =
                broker.getAll(new StavkaEvidencijeKursa(), "WHERE idEvidencijaKursa=" + ek.getIdEvidencijaKursa());

        List<StavkaEvidencijeKursa> stareStavke = new java.util.ArrayList<>();
        for (ApstraktniDomenskiObjekat ado : stareAdoStavke) {
            stareStavke.add((StavkaEvidencijeKursa) ado);
        }

        List<StavkaEvidencijeKursa> noveStavke = ek.getStavke();

        //INSERT ili UPDATE
        for (StavkaEvidencijeKursa klijentskaStavka : noveStavke) {
            klijentskaStavka.setEvidencijaKursa(ek);

            boolean pronadjena = false;

            for (StavkaEvidencijeKursa baznaStavka : stareStavke) {
                if (klijentskaStavka.getRb() == baznaStavka.getRb()) {
                    pronadjena = true;
                    break;
                }
            }

            if (pronadjena) {
                broker.edit(klijentskaStavka);
            } else {
                broker.add(klijentskaStavka);
            }
        }

        //DELETE
        for (StavkaEvidencijeKursa baznaStavka : stareStavke) {
            boolean iDaljePostoji = false;

            for (StavkaEvidencijeKursa klijentskaStavka : noveStavke) {
                if (baznaStavka.getRb() == klijentskaStavka.getRb()) {
                    iDaljePostoji = true;
                    break;
                }
            }

            if (!iDaljePostoji) {
                broker.delete(baznaStavka);
            }
        }
    }
}
