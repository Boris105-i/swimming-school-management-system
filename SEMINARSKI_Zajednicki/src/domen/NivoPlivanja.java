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
public class NivoPlivanja implements ApstraktniDomenskiObjekat{
    private int idNivoPlivanja;
    private String nivo;
    private String opis;

    public NivoPlivanja() {
    }

    public NivoPlivanja(int idNivoPlivanja, String nivo, String opis) {
        this.idNivoPlivanja = idNivoPlivanja;
        this.nivo = nivo;
        this.opis = opis;
    }

    public int getIdNivoPlivanja() {
        return idNivoPlivanja;
    }

    public void setIdNivoPlivanja(int idNivoPlivanja) {
        this.idNivoPlivanja = idNivoPlivanja;
    }

    public String getNivo() {
        return nivo;
    }

    public void setNivo(String nivo) {
        this.nivo = nivo;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    @Override
    public String toString() {
        return nivo;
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
        final NivoPlivanja other = (NivoPlivanja) obj;
        return this.idNivoPlivanja == other.idNivoPlivanja;
    }

    

    @Override
    public String vratiNazivTabele() {
        return "nivoplivanja";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()){
            int nivoPlivanjaId = rs.getInt("idNivoPlivanja");
            String nivo = rs.getString("nivo");
            String opis = rs.getString("opis");
            
            NivoPlivanja np = new NivoPlivanja(nivoPlivanjaId, nivo, opis);
            lista.add(np);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "nivo,opis";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+nivo+"','"+opis+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "nivoplivanja.idNivoPlivanja="+idNivoPlivanja;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (!rs.next()) return null;
                return new NivoPlivanja(
                rs.getInt("idNivoPlivanja"),
                rs.getString("nivo"),
                rs.getString("opis")
        );
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "nivo='"+nivo+"', opis='"+opis+"'";
    }

    @Override
    public void postaviGenerisaniPrimarniKljuc(int id) {
        
    }
    
    
    
    
}
