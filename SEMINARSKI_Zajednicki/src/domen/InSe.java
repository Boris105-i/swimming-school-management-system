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
public class InSe implements ApstraktniDomenskiObjekat{
    private Instruktor instruktor;
    private Sertifikat sertifikat;
    private Date datumIzdavanja;

    public InSe() {
    }

    public InSe(Instruktor instruktor, Sertifikat sertifikat, Date datumIzdavanja) {
        this.instruktor = instruktor;
        this.sertifikat = sertifikat;
        this.datumIzdavanja = datumIzdavanja;
    }

    public Instruktor getInstruktor() {
        return instruktor;
    }

    public void setInstruktor(Instruktor instruktor) {
        this.instruktor = instruktor;
    }

    public Sertifikat getSertifikat() {
        return sertifikat;
    }

    public void setSertifikat(Sertifikat sertifikat) {
        this.sertifikat = sertifikat;
    }

    public Date getDatumIzdavanja() {
        return datumIzdavanja;
    }

    public void setDatumIzdavanja(Date datumIzdavanja) {
        this.datumIzdavanja = datumIzdavanja;
    }

    @Override
    public String toString() {
        return "InSe{" + "instruktor=" + instruktor + ", sertifikat=" + sertifikat + ", datumIzdavanja=" + datumIzdavanja + '}';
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
        final InSe other = (InSe) obj;
        if (!Objects.equals(this.instruktor, other.instruktor)) {
            return false;
        }
        if (!Objects.equals(this.sertifikat, other.sertifikat)) {
            return false;
        }
        return Objects.equals(this.datumIzdavanja, other.datumIzdavanja);
    }

    @Override
    public String vratiNazivTabele() {
        return "inse";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Instruktor i = new Instruktor(
                rs.getInt("i_id"),
                rs.getString("i_ime"),
                rs.getString("i_prezime"),
                rs.getString("i_kor"),
                rs.getString("i_sifra")
            );

            Sertifikat s = new Sertifikat(
                rs.getInt("s_id"),
                rs.getString("s_naziv"),
                rs.getString("s_inst")
            );

            java.sql.Date d = rs.getDate("inse_datum");
            lista.add(new InSe(i, s, d));
        }
    return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "idInstruktor,idSertifikat,datumIzdavanja";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return instruktor.getIdInstruktor()+","+sertifikat.getIdSertifikat()+",'"+new java.sql.Date(datumIzdavanja.getTime())+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idInstruktor="+instruktor.getIdInstruktor()+" AND idSertifikat="+sertifikat.getIdSertifikat();
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (!rs.next()) return null;

        Instruktor i = new Instruktor(
            rs.getInt("i_id"),
            rs.getString("i_ime"),
            rs.getString("i_prezime"),
            rs.getString("i_kor"),
            rs.getString("i_sifra")
        );

        Sertifikat s = new Sertifikat(
            rs.getInt("s_id"),
            rs.getString("s_naziv"),
            rs.getString("s_inst")
        );

        java.sql.Date d = rs.getDate("inse_datum");
        return new InSe(i, s, d);
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        //return "idInstruktor="+instruktor.getIdInstruktor()+", idSertifikat="+sertifikat.getIdSertifikat()+", datumIzdavanja='"+datumIzdavanja+"'";
        java.sql.Date di = new java.sql.Date(datumIzdavanja.getTime());
        return "datumIzdavanja='" + di + "'";
    }

    @Override
    public void postaviGenerisaniPrimarniKljuc(int id) {
        
    }
}
