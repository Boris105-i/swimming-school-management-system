/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author ICHAGIC
 */
public class EvidencijaKursa implements ApstraktniDomenskiObjekat{
    private int idEvidencijaKursa;
    private Date datumUpisa;
    private Date datumZavrsetka;
    private int ukupnoTrajanje;
    private double ukupnaCena;
    private Instruktor instruktor;
    private Ucenik ucenik;
     
    private List<StavkaEvidencijeKursa> stavke = new ArrayList<>();

    public EvidencijaKursa() {
    }

    public EvidencijaKursa(int idEvidencijaKursa, Date datumUpisa,
            Date datumZavrsetka, int ukupnoTrajanje,
            double ukupnaCena, Instruktor instruktor, Ucenik ucenik) {
        this.idEvidencijaKursa = idEvidencijaKursa;
        this.datumUpisa = datumUpisa;
        this.datumZavrsetka = datumZavrsetka;
        this.ukupnoTrajanje = ukupnoTrajanje;
        this.ukupnaCena = ukupnaCena;
        this.instruktor = instruktor;
        this.ucenik = ucenik;
    }

    public int getIdEvidencijaKursa() {
        return idEvidencijaKursa;
    }

    public void setIdEvidencijaKursa(int idEvidencijaKursa) {
        this.idEvidencijaKursa = idEvidencijaKursa;
    }

    public Date getDatumUpisa() {
        return datumUpisa;
    }

    public void setDatumUpisa(Date datumUpisa) {
        this.datumUpisa = datumUpisa;
    }

    public Date getDatumZavrsetka() {
        return datumZavrsetka;
    }

    public void setDatumZavrsetka(Date datumZavrsetka) {
        this.datumZavrsetka = datumZavrsetka;
    }

    public int getUkupnoTrajanje() {
        return ukupnoTrajanje;
    }

    public void setUkupnoTrajanje(int ukupnoTrajanje) {
        this.ukupnoTrajanje = ukupnoTrajanje;
    }

    public double getUkupnaCena() {
        return ukupnaCena;
    }

    public void setUkupnaCena(double ukupnaCena) {
        this.ukupnaCena = ukupnaCena;
    }

    public Instruktor getInstruktor() {
        return instruktor;
    }

    public void setInstruktor(Instruktor instruktor) {
        this.instruktor = instruktor;
    }

    public Ucenik getUcenik() {
        return ucenik;
    }

    public void setUcenik(Ucenik ucenik) {
        this.ucenik = ucenik;
    }

    public List<StavkaEvidencijeKursa> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaEvidencijeKursa> stavke) {
        this.stavke = stavke;
    }

    @Override
    public String toString() {
        return "EvidencijaKursa{" + "datumUpisa=" + datumUpisa + ", datumZavrsetka=" + datumZavrsetka + ", ukupnoTrajanje=" + ukupnoTrajanje + ", ukupnaCena=" + ukupnaCena + ", instruktor=" + instruktor + ", ucenik=" + ucenik + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final EvidencijaKursa other = (EvidencijaKursa) obj;
        if (this.ukupnoTrajanje != other.ukupnoTrajanje) {
            return false;
        }
        if (Double.doubleToLongBits(this.ukupnaCena) != Double.doubleToLongBits(other.ukupnaCena)) {
            return false;
        }
        if (!Objects.equals(this.datumUpisa, other.datumUpisa)) {
            return false;
        }
        if (!Objects.equals(this.datumZavrsetka, other.datumZavrsetka)) {
            return false;
        }
        if (!Objects.equals(this.instruktor, other.instruktor)) {
            return false;
        }
        return Objects.equals(this.ucenik, other.ucenik);
    }

    @Override
    public String vratiNazivTabele() {
        return "evidencijakursa";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

        while (rs.next()) {
            // EvidencijaKursa
            int ekId = rs.getInt("ek_id");
            java.sql.Date datumUpisa = rs.getDate("ek_upis");
            java.sql.Date datumZavrsetka = rs.getDate("ek_zavrsetak");
            int ukupnoTrajanje = rs.getInt("ek_trajanje");
            double ukupnaCena = rs.getDouble("ek_cena");

            // Instruktor
            int iId = rs.getInt("i_id");
            String iIme = rs.getString("i_ime");
            String iPrezime = rs.getString("i_prezime");
            String iKorIme = rs.getString("i_user");
            String iSifra = rs.getString("i_sifra");
            Instruktor instruktor = new Instruktor(iId, iIme, iPrezime, iKorIme, iSifra);

            // NivoPlivanja (ide u Ucenik)
            int nId = rs.getInt("np_id");
            String nNivo = rs.getString("np_nivo");
            String nOpis = rs.getString("np_opis");
            NivoPlivanja nivo = new NivoPlivanja(nId, nNivo, nOpis);

            // Ucenik
            int uId = rs.getInt("u_id");
            String uIme = rs.getString("u_ime");
            String uPrezime = rs.getString("u_prezime");
            String uEmail = rs.getString("u_email");
            Ucenik ucenik = new Ucenik(uId, uIme, uPrezime, uEmail, nivo);

            EvidencijaKursa ek = new EvidencijaKursa(
                ekId,
                datumUpisa,
                datumZavrsetka,
                ukupnoTrajanje,
                ukupnaCena,
                instruktor,
                ucenik
            );


            lista.add(ek);
        }

        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datumUpisa,datumZavrsetka,ukupnoTrajanje,ukupnaCena,idInstruktor,idUcenik";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        java.sql.Date du = (datumUpisa == null)
            ? new java.sql.Date(System.currentTimeMillis())
            : new java.sql.Date(datumUpisa.getTime());

        java.sql.Date dz = (datumZavrsetka == null)
            ? new java.sql.Date(System.currentTimeMillis())
            : new java.sql.Date(datumZavrsetka.getTime());

        int trajanjeZaUpis = ukupnoTrajanje;
        double cenaZaUpis = ukupnaCena;

        int instruktorId = (instruktor == null) ? 1 : instruktor.getIdInstruktor();
        int ucenikId = (ucenik == null) ? 1 : ucenik.getIdUcenik();

        return "'" + du + "','" + dz + "'," + trajanjeZaUpis + "," + cenaZaUpis + "," + instruktorId + "," + ucenikId;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idEvidencijaKursa="+idEvidencijaKursa;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (!rs.next()) return null;

        int ekId = rs.getInt("ek_id");
        java.sql.Date datumUpisa = rs.getDate("ek_upis");
        java.sql.Date datumZavrsetka = rs.getDate("ek_zavrsetak");
        int ukupnoTrajanje = rs.getInt("ek_trajanje");
        double ukupnaCena = rs.getDouble("ek_cena");

        int iId = rs.getInt("i_id");
        String iIme = rs.getString("i_ime");
        String iPrezime = rs.getString("i_prezime");
        String iKorIme = rs.getString("i_korIme");
        String iSifra = rs.getString("i_sifra");
        Instruktor instruktor = new Instruktor(iId, iIme, iPrezime, iKorIme, iSifra);

        int nId = rs.getInt("n_id");
        String nNivo = rs.getString("n_nivo");
        String nOpis = rs.getString("n_opis");
        NivoPlivanja nivo = new NivoPlivanja(nId, nNivo, nOpis);

        int uId = rs.getInt("u_id");
        String uIme = rs.getString("u_ime");
        String uPrezime = rs.getString("u_prezime");
        String uEmail = rs.getString("u_email");
        Ucenik ucenik = new Ucenik(uId, uIme, uPrezime, uEmail, nivo);

        return new EvidencijaKursa(
            ekId,
            datumUpisa,
            datumZavrsetka,
            ukupnoTrajanje,
            ukupnaCena,
            instruktor,
            ucenik
        );
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        java.sql.Date du = new java.sql.Date(datumUpisa.getTime());
        java.sql.Date dz = new java.sql.Date(datumZavrsetka.getTime());
        return "datumUpisa='"+du+"', datumZavrsetka='"+dz+"', ukupnoTrajanje="+ukupnoTrajanje+", ukupnaCena="+ukupnaCena+", idInstruktor="+instruktor.getIdInstruktor()+", idUcenik="+ucenik.getIdUcenik();
    }

    @Override
    public void postaviGenerisaniPrimarniKljuc(int id) {
        setIdEvidencijaKursa(id);
    }
}