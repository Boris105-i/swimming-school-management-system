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
public class StavkaEvidencijeKursa implements ApstraktniDomenskiObjekat{
    private EvidencijaKursa evidencijaKursa;
    private int rb;
    
    private Date datumPrisustva;
    private int ocena;
    private int trajanje;
    private double cena;
    private int brojTreninga;
    private double cenaStavke;
    
    private PlanTreninga planTreninga;

    public StavkaEvidencijeKursa() {
    }

    public StavkaEvidencijeKursa(EvidencijaKursa evidencijaKursa, int rb,
            Date datumPrisustva, int ocena, int trajanje, double cena,
            int brojTreninga, double cenaStavke, PlanTreninga planTreninga) {
        this.evidencijaKursa = evidencijaKursa;
        this.rb = rb;
        this.datumPrisustva = datumPrisustva;
        this.ocena = ocena;
        this.trajanje = trajanje;
        this.cena = cena;
        this.brojTreninga = brojTreninga;
        this.cenaStavke = cenaStavke;
        this.planTreninga = planTreninga;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public Date getDatumPrisustva() {
        return datumPrisustva;
    }

    public void setDatumPrisustva(Date datumPrisustva) {
        this.datumPrisustva = datumPrisustva;
    }

    public int getOcena() {
        return ocena;
    }

    public void setOcena(int ocena) {
        this.ocena = ocena;
    }

    public int getTrajanje() {
        return trajanje;
    }

    public void setTrajanje(int trajanje) {
        this.trajanje = trajanje;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public int getBrojTreninga() {
        return brojTreninga;
    }

    public void setBrojTreninga(int brojTreninga) {
        this.brojTreninga = brojTreninga;
    }

    public double getCenaStavke() {
        return cenaStavke;
    }

    public void setCenaStavke(double cenaStavke) {
        this.cenaStavke = cenaStavke;
    }

    public EvidencijaKursa getEvidencijaKursa() {
        return evidencijaKursa;
    }

    public void setEvidencijaKursa(EvidencijaKursa evidencijaKursa) {
        this.evidencijaKursa = evidencijaKursa;
    }

    public PlanTreninga getPlanTreninga() {
        return planTreninga;
    }

    public void setPlanTreninga(PlanTreninga planTreninga) {
        this.planTreninga = planTreninga;
    }

    @Override
    public String toString() {
        return "StavkaEvidencijeKursa{" + "evidencijaKursa=" + evidencijaKursa + ", rb=" + rb + ", datumPrisustva=" + datumPrisustva + ", ocena=" + ocena + ", trajanje=" + trajanje + ", cena=" + cena + ", brojTreninga=" + brojTreninga + ", cenaStavke=" + cenaStavke + ", planTreninga=" + planTreninga + '}';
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
        final StavkaEvidencijeKursa other = (StavkaEvidencijeKursa) obj;
        if (this.rb != other.rb) {
            return false;
        }
        return Objects.equals(this.evidencijaKursa, other.evidencijaKursa);
    }
    

    @Override
    public String vratiNazivTabele() {
        return "stavkaevidencijekursa";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

        while (rs.next()) {
            EvidencijaKursa ek = new EvidencijaKursa();

            int idEk;
            try {
                idEk = rs.getInt("s_ek");
            } catch (Exception e) {
                idEk = rs.getInt("idEvidencijaKursa");
            }
            ek.setIdEvidencijaKursa(idEk);

            PlanTreninga pt = new PlanTreninga();
            try {
                pt.setIdPlanTreninga(rs.getInt("pt_id"));
                try {
                    pt.setNaziv(rs.getString("pt_naziv"));
                } catch (Exception e) {
                }
                try {
                    pt.setCena(rs.getDouble("pt_cena"));
                } catch (Exception e) {
                }
            } catch (Exception e) {
                pt.setIdPlanTreninga(rs.getInt("idPlanTreninga"));
                try {
                    pt.setNaziv(rs.getString("naziv"));
                } catch (Exception ex) {
                }
                try {
                    pt.setCena(rs.getDouble("cena"));
                } catch (Exception ex) {
                }
            }

            StavkaEvidencijeKursa s = new StavkaEvidencijeKursa();
            s.setEvidencijaKursa(ek);

            try {
                s.setRb(rs.getInt("s_rb"));
                s.setDatumPrisustva(rs.getDate("s_datum"));
                s.setOcena(rs.getInt("s_ocena"));
                s.setTrajanje(rs.getInt("s_trajanje"));
                s.setBrojTreninga(rs.getInt("s_broj"));
                s.setCena(rs.getDouble("s_cena"));
                s.setCenaStavke(rs.getDouble("s_cenaStavke"));
            } catch (Exception e) {
                s.setRb(rs.getInt("rb"));
                s.setDatumPrisustva(rs.getDate("datumPrisustva"));
                s.setOcena(rs.getInt("ocena"));
                s.setTrajanje(rs.getInt("trajanje"));
                s.setBrojTreninga(rs.getInt("brojTreninga"));
                s.setCena(rs.getDouble("cena"));
                s.setCenaStavke(rs.getDouble("cenaStavke"));
            }

            s.setPlanTreninga(pt);

            lista.add(s);
        }

        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "idEvidencijaKursa,rb,datumPrisustva,ocena,trajanje,brojTreninga,cena,cenaStavke,idPlanTreninga";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        java.sql.Date sqlDatum = new java.sql.Date(datumPrisustva.getTime());
        return evidencijaKursa.getIdEvidencijaKursa()+","+rb+",'"+sqlDatum+"',"+ocena+","+trajanje+","+brojTreninga+","+cena+","+cenaStavke+","+planTreninga.getIdPlanTreninga();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idEvidencijaKursa=" + evidencijaKursa.getIdEvidencijaKursa() + " AND rb=" + rb;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (!rs.next()) {
            return null;
        }

        EvidencijaKursa ek = new EvidencijaKursa();

        int idEk;
        try {
            idEk = rs.getInt("s_ek");
        } catch (Exception e) {
            idEk = rs.getInt("idEvidencijaKursa");
        }
        ek.setIdEvidencijaKursa(idEk);

        PlanTreninga pt = new PlanTreninga();
        try {
            pt.setIdPlanTreninga(rs.getInt("pt_id"));
            try {
                pt.setNaziv(rs.getString("pt_naziv"));
            } catch (Exception e) {
            }
            try {
                pt.setCena(rs.getDouble("pt_cena"));
            } catch (Exception e) {
            }
        } catch (Exception e) {
            pt.setIdPlanTreninga(rs.getInt("idPlanTreninga"));
            try {
                pt.setNaziv(rs.getString("naziv"));
            } catch (Exception ex) {
            }
            try {
                pt.setCena(rs.getDouble("cena"));
            } catch (Exception ex) {
            }
        }

        StavkaEvidencijeKursa s = new StavkaEvidencijeKursa();
        s.setEvidencijaKursa(ek);

        try {
            s.setRb(rs.getInt("s_rb"));
            s.setDatumPrisustva(rs.getDate("s_datum"));
            s.setOcena(rs.getInt("s_ocena"));
            s.setTrajanje(rs.getInt("s_trajanje"));
            s.setBrojTreninga(rs.getInt("s_broj"));
            s.setCena(rs.getDouble("s_cena"));
            s.setCenaStavke(rs.getDouble("s_cenaStavke"));
        } catch (Exception e) {
            s.setRb(rs.getInt("rb"));
            s.setDatumPrisustva(rs.getDate("datumPrisustva"));
            s.setOcena(rs.getInt("ocena"));
            s.setTrajanje(rs.getInt("trajanje"));
            s.setBrojTreninga(rs.getInt("brojTreninga"));
            s.setCena(rs.getDouble("cena"));
            s.setCenaStavke(rs.getDouble("cenaStavke"));
        }

        s.setPlanTreninga(pt);

        return s;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "datumPrisustva='" + new java.sql.Date(datumPrisustva.getTime()) + "', " +
           "ocena=" + ocena + ", " +
           "trajanje=" + trajanje + ", " +
           "brojTreninga=" + brojTreninga + ", " +
           "cena=" + cena + ", " +
           "cenaStavke=" + cenaStavke + ", " +
           "idPlanTreninga=" + planTreninga.getIdPlanTreninga();
    }

    @Override
    public void postaviGenerisaniPrimarniKljuc(int id) {
        
    }
    
}
