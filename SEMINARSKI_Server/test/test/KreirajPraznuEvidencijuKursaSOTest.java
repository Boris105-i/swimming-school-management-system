/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import domen.EvidencijaKursa;
import operacija.evidencijaKursa.KreirajPraznuEvidencijuKursaSO;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 *
 * @author ICHAGIC
 */
public class KreirajPraznuEvidencijuKursaSOTest extends TestBase{
    
    private final KreirajPraznuEvidencijuKursaSO so = new KreirajPraznuEvidencijuKursaSO();

    @Test
    public void createSuccessTest() throws Exception {
        EvidencijaKursa ek = new EvidencijaKursa();

        so.izvrsi(ek, null);

        assertNotNull(ek);
        assertTrue(ek.getIdEvidencijaKursa() > 0);
    }

    @Test(expected = Exception.class)
    public void createNullTest() throws Exception {
        so.izvrsi(null, null);
    }
}
