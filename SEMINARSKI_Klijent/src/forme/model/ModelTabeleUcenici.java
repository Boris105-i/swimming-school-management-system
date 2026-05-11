/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.NivoPlivanja;
import domen.Ucenik;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author ICHAGIC
 */
public class ModelTabeleUcenici extends AbstractTableModel {
    
    List<Ucenik> lista;
    String[] kolone = {"id", "ime", "prezime", "email", "nivo plivanja"};

    public ModelTabeleUcenici(List<Ucenik> lista) {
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
        Ucenik u = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return u.getIdUcenik();
            case 1:
                return u.getIme();
            case 2:
                return u.getPrezime();
            case 3:
                return u.getEmail();
            case 4:
                return u.getNivoPlivanja().getNivo();    
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Ucenik> getLista() {
        return lista;
    }

    public void setLista(List<Ucenik> lista) {
        this.lista = lista;
    }

    public void pretrazi(String ime, String prezime, String email, NivoPlivanja nivopl) {
        List<Ucenik> filteredList = lista.stream()
                .filter(u -> (ime==null || ime.isEmpty() || u.getIme().toLowerCase().contains(ime.toLowerCase())))
                .filter(u -> (prezime==null || prezime.isEmpty() || u.getPrezime().toLowerCase().contains(prezime.toLowerCase())))
                .filter(u -> (email==null || email.isEmpty() || u.getEmail().toLowerCase().contains(email.toLowerCase())))
                .filter(u -> (nivopl==null || u.getNivoPlivanja().equals(nivopl)))
                .collect(Collectors.toList());
        this.lista = filteredList;
        fireTableDataChanged();
    }
    
    
    
}
