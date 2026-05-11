/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.EvidencijaKursa;
import domen.StavkaEvidencijeKursa;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author ICHAGIC
 */
public class ModelTabeleStavkaEvidencijeKursa extends AbstractTableModel {
    
    List<StavkaEvidencijeKursa> lista;
    String[] kolone = {"rb", "datum prisustva", "ocena", "broj treninga", "trajanje", "cena", "cena stavke", "plan treninga"};

    public ModelTabeleStavkaEvidencijeKursa() {
        this.lista = new ArrayList<>();
    }
    
    public ModelTabeleStavkaEvidencijeKursa(List<StavkaEvidencijeKursa> lista) {
        this.lista = lista;
    }
    
    
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaEvidencijeKursa sek = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return sek.getRb();
            case 1:
                return sek.getDatumPrisustva();
            case 2:
                return sek.getOcena();
            case 3:
                return sek.getBrojTreninga();
            case 4:
                return sek.getTrajanje();
            case 5:
                return sek.getCena();
            case 6:
                return sek.getCenaStavke();
            case 7:
                return sek.getPlanTreninga().getNaziv();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    public void dodajStavku(StavkaEvidencijeKursa s) {
        int maxRb = 0;
        for (StavkaEvidencijeKursa stavka : lista) {
            if (stavka.getRb() > maxRb) {
                maxRb = stavka.getRb();
            }
        }
        s.setRb(maxRb + 1);
        lista.add(s);
        fireTableDataChanged();
    }

    public void obrisiStavku(int row) {
        lista.remove(row);
        //renumerisi();
        fireTableDataChanged();
    }

    /*private void renumerisi() {
        for (int i = 0; i < lista.size(); i++) {
            lista.get(i).setRb(i + 1);
        }
    }*/

    public List<StavkaEvidencijeKursa> getLista() {
        return lista;
    }

    public void setLista(List<StavkaEvidencijeKursa> lista) {
        this.lista = lista;
    }
}
