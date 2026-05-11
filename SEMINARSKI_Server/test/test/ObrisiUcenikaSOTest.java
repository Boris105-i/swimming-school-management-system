package test;

import domen.Ucenik;
import operacija.ucenici.KreirajPraznogUcenikaSO;
import operacija.ucenici.ObrisiUcenikaSO;
import org.junit.Test;

import static org.junit.Assert.*;

public class ObrisiUcenikaSOTest extends TestBase {

    private final KreirajPraznogUcenikaSO soKreiraj = new KreirajPraznogUcenikaSO();
    private final ObrisiUcenikaSO soObrisi = new ObrisiUcenikaSO();

    @Test
    public void deleteSuccessTest() throws Exception {
        Ucenik u = new Ucenik();
        soKreiraj.izvrsi(u, null);

        assertNotNull(u);
        assertTrue(u.getIdUcenik() > 0);

        soObrisi.izvrsi(u, null);

        assertTrue(u.getIdUcenik() > 0);
    }

    @Test(expected = Exception.class)
    public void deleteNullTest() throws Exception {
        soObrisi.izvrsi(null, null);
    }
}
