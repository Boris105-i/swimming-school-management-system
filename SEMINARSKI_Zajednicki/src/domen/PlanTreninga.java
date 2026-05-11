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
public class PlanTreninga implements ApstraktniDomenskiObjekat{
    private int idPlanTreninga;
    private String naziv;
    private double cena;

    public PlanTreninga() {
    }

    public PlanTreninga(int idPlanTreninga, String naziv, double cena) {
        this.idPlanTreninga = idPlanTreninga;
        this.naziv = naziv;
        this.cena = cena;
    }

    public int getIdPlanTreninga() {
        return idPlanTreninga;
    }

    public void setIdPlanTreninga(int idPlanTreninga) {
        this.idPlanTreninga = idPlanTreninga;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    @Override
    public String toString() {
        return naziv;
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
        final PlanTreninga other = (PlanTreninga) obj;
        if (Double.doubleToLongBits(this.cena) != Double.doubleToLongBits(other.cena)) {
            return false;
        }
        return Objects.equals(this.naziv, other.naziv);
    }

    @Override
    public String vratiNazivTabele() {
        return "plantreninga";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()){
            int planTreningaId = rs.getInt("idPlanTreninga");
            String naziv = rs.getString("naziv");
            Double cena = rs.getDouble("cena");
            
            PlanTreninga pt = new PlanTreninga(planTreningaId, naziv, cena);
            lista.add(pt);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv,cena";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+naziv+"',"+cena;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "plantreninga.idPlanTreninga="+idPlanTreninga;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if(!rs.next()) return null;
            return new PlanTreninga(
            rs.getInt("idPlanTreninga"),
            rs.getString("naziv"),
            rs.getDouble("cena")
        );
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "naziv='"+naziv+"', cena="+cena;
    }

    @Override
    public void postaviGenerisaniPrimarniKljuc(int id) {
        
    }
    
    
}
