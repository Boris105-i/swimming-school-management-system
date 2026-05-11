/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author ICHAGIC
 */
public class Ucenik implements ApstraktniDomenskiObjekat{
    private int idUcenik;
    private String ime;
    private String prezime;
    private String email;
    private NivoPlivanja nivoPlivanja;

    public Ucenik() {
    }

    public Ucenik(int idUcenik, String ime, String prezime, String email, NivoPlivanja nivoPlivanja) {
        this.idUcenik = idUcenik;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.nivoPlivanja = nivoPlivanja;
    }

    public int getIdUcenik() {
        return idUcenik;
    }

    public void setIdUcenik(int idUcenik) {
        this.idUcenik = idUcenik;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public NivoPlivanja getNivoPlivanja() {
        return nivoPlivanja;
    }

    public void setNivoPlivanja(NivoPlivanja nivoPlivanja) {
        this.nivoPlivanja = nivoPlivanja;
    }

    @Override
    public String toString() {
        return ime +" "+prezime;
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final Ucenik other = (Ucenik) obj;
        if (!Objects.equals(this.ime, other.ime)) {
            return false;
        }
        if (!Objects.equals(this.prezime, other.prezime)) {
            return false;
        }
        return Objects.equals(this.email, other.email);
    }

    @Override
    public String vratiNazivTabele() {
        return "ucenik";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

        while (rs.next()) {

            int ucenikId = rs.getInt("idUcenik");
            String ime = rs.getString("ime");
            String prezime = rs.getString("prezime");
            String email = rs.getString("email");

            int nivoId = rs.getInt("idNivoPlivanja");
            String nivoNaziv = rs.getString("nivo");
            String opis = rs.getString("opis");

            NivoPlivanja nivo = new NivoPlivanja(nivoId, nivoNaziv, opis);

            Ucenik u = new Ucenik(ucenikId, ime, prezime, email, nivo);

            lista.add(u);
        }

        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime,prezime,email,idNivoPlivanja";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        String imeZaUpis = (ime == null || ime.trim().isEmpty()) ? "/" : ime;
        String prezimeZaUpis = (prezime == null || prezime.trim().isEmpty()) ? "/" : prezime;
        String emailZaUpis = (email == null || email.trim().isEmpty()) ? "/" : email;

        int nivoId = (nivoPlivanja == null) ? 1 : nivoPlivanja.getIdNivoPlivanja();

        return "'" + imeZaUpis + "','" + prezimeZaUpis + "','" + emailZaUpis + "'," + nivoId;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "ucenik.idUcenik="+idUcenik;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (!rs.next()) return null;
        int uId = rs.getInt("idUcenik");
        String ime = rs.getString("ime");
        String prezime = rs.getString("prezime");
        String email = rs.getString("email");

        int nivoId = rs.getInt("idNivoPlivanja");
        String nivoNaziv = rs.getString("nivo");
        String opis = rs.getString("opis");
        NivoPlivanja nivo = new NivoPlivanja(nivoId, nivoNaziv, opis);

        return new Ucenik(uId, ime, prezime, email, nivo);
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime='"+ime+"', prezime='"+prezime+"', email='"+email+"', idNivoPlivanja="+nivoPlivanja.getIdNivoPlivanja();
    }

    @Override
    public void postaviGenerisaniPrimarniKljuc(int id) {
        setIdUcenik(id);
    }
    
    
}
