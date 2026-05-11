/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.kursevi;

import domen.EvidencijaKursa;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author ICHAGIC
 */
public class UcitajKurseveSO extends ApstraktnaGenerickaOperacija {

    List<EvidencijaKursa> kursevi;
    @Override
    protected void preduslovi(Object param) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        kursevi = broker.getAll(new EvidencijaKursa(), " JOIN instruktor ON evidencijakursa.idInstruktor=instruktor.idInstruktor JOIN ucenik ON evidencijakursa.idUcenik=ucenik.idUcenik JOIN nivoplivanja ON ucenik.idNivoPlivanja=nivoplivanja.idNivoPlivanja");
    }

    public List<EvidencijaKursa> getKursevi() {
        return kursevi;
    }
}
