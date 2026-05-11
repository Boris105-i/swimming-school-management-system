/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.EvidencijaKursa;
import domen.Instruktor;
import domen.Ucenik;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author ICHAGIC
 */
public class ModelTabelaEvidencijaKursa extends AbstractTableModel {
     private List<EvidencijaKursa> lista;
    private List<EvidencijaKursa> original;
    private final String[] kolone = {
        "id", "instruktor", "ucenik", "datum upisa", "datum zavrsetka", "ukupno trajanje", "ukupna cena"
    };

    public ModelTabelaEvidencijaKursa(List<EvidencijaKursa> lista) {
        this.lista = new ArrayList<>(lista);
        this.original = new ArrayList<>(lista);
    }

    @Override
    public int getRowCount() { return lista.size(); }

    @Override
    public int getColumnCount() { return kolone.length; }

    @Override
    public String getColumnName(int column) { return kolone[column]; }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        EvidencijaKursa ek = lista.get(rowIndex);
        switch (columnIndex) {
            case 0: return ek.getIdEvidencijaKursa();
            case 1: return ek.getInstruktor().getIme() + " " + ek.getInstruktor().getPrezime();
            case 2: return ek.getUcenik().getIme() + " " + ek.getUcenik().getPrezime();
            case 3: return ek.getDatumUpisa();
            case 4: return ek.getDatumZavrsetka();
            case 5: return ek.getUkupnoTrajanje();
            case 6: return ek.getUkupnaCena();
            default: return null;
        }
    }

    public List<EvidencijaKursa> getLista() { return lista; }

    public void reset() {
        this.lista = new ArrayList<>(original);
        fireTableDataChanged();
    }

    public int pretrazi(Instruktor instruktor, Ucenik ucenik) {
        this.lista = original.stream()
                .filter(ek -> instruktor == null || ek.getInstruktor().equals(instruktor))
                .filter(ek -> ucenik == null || ek.getUcenik().equals(ucenik))
                .collect(Collectors.toList());
        fireTableDataChanged();
        return lista.size();
    }
}
