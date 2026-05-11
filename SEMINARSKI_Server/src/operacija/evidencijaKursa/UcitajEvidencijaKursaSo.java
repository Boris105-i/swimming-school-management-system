/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.evidencijaKursa;

import domen.ApstraktniDomenskiObjekat;
import domen.EvidencijaKursa;
import domen.StavkaEvidencijeKursa;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;
import repository.db.impl.DBBroker;

/**
 *
 * @author ICHAGIC
 */
public class UcitajEvidencijaKursaSo extends ApstraktnaGenerickaOperacija {
    private List<EvidencijaKursa> lista;

    public List<EvidencijaKursa> getLista() {
        return lista;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof EvidencijaKursa)) {
            throw new Exception("Sistem ne može da učita evidencije kursa");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {

        EvidencijaKursa ek = (EvidencijaKursa) param;

        String upit =
            "SELECT " +
            " ek.idEvidencijaKursa AS ek_id, ek.datumUpisa AS ek_upis, ek.datumZavrsetka AS ek_zavrsetak, " +
            " ek.ukupnoTrajanje AS ek_trajanje, ek.ukupnaCena AS ek_cena, " +
            " i.idInstruktor AS i_id, i.ime AS i_ime, i.prezime AS i_prezime, i.korisnickoIme AS i_user, i.sifra AS i_sifra, " +
            " u.idUcenik AS u_id, u.ime AS u_ime, u.prezime AS u_prezime, u.email AS u_email, " +
            " np.idNivoPlivanja AS np_id, np.nivo AS np_nivo, np.opis AS np_opis " +
            "FROM evidencijakursa ek " +
            "JOIN instruktor i ON ek.idInstruktor = i.idInstruktor " +
            "JOIN ucenik u ON ek.idUcenik = u.idUcenik " +
            "JOIN nivoplivanja np ON u.idNivoPlivanja = np.idNivoPlivanja ";

        List<ApstraktniDomenskiObjekat> rez = ((DBBroker) broker).getAllCustom(ek, upit);

        lista = new ArrayList<>();
        for (ApstraktniDomenskiObjekat ado : rez) {
            EvidencijaKursa evidencija = (EvidencijaKursa) ado;

            String upitStavke =
                "SELECT " +
                " s.idEvidencijaKursa AS s_ek, s.rb AS s_rb, s.datumPrisustva AS s_datum, " +
                " s.ocena AS s_ocena, s.trajanje AS s_trajanje, s.brojTreninga AS s_broj, " +
                " s.cena AS s_cena, s.cenaStavke AS s_cenaStavke, " +
                " pt.idPlanTreninga AS pt_id, pt.naziv AS pt_naziv, pt.cena AS pt_cena " +
                "FROM stavkaevidencijekursa s " +
                "JOIN plantreninga pt ON s.idPlanTreninga = pt.idPlanTreninga " +
                "WHERE s.idEvidencijaKursa = " + evidencija.getIdEvidencijaKursa() + " " +
                "ORDER BY s.rb";

            List<ApstraktniDomenskiObjekat> adoStavke =
                    ((DBBroker) broker).getAllCustom(new StavkaEvidencijeKursa(), upitStavke);

            List<StavkaEvidencijeKursa> stavke = new ArrayList<>();
            for (ApstraktniDomenskiObjekat s : adoStavke) {
                StavkaEvidencijeKursa stavka = (StavkaEvidencijeKursa) s;
                stavka.setEvidencijaKursa(evidencija);
                stavke.add(stavka);
            }

            evidencija.setStavke(stavke);
            lista.add(evidencija);
        }
    }
}
