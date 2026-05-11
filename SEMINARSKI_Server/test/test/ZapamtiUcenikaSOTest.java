package test;

import domen.NivoPlivanja;
import domen.Ucenik;
import operacija.ucenici.KreirajPraznogUcenikaSO;
import operacija.ucenici.ZapamtiUcenikaSO;
import org.junit.Test;

import static org.junit.Assert.*;

public class ZapamtiUcenikaSOTest extends TestBase {

    private final KreirajPraznogUcenikaSO soKreiraj = new KreirajPraznogUcenikaSO();
    private final ZapamtiUcenikaSO soZapamti = new ZapamtiUcenikaSO();

    @Test
    public void saveSuccessTest() throws Exception {
        //Kreiranje praznog učenika
        Ucenik u = new Ucenik();
        soKreiraj.izvrsi(u, null);

        assertNotNull(u);
        assertTrue(u.getIdUcenik() > 0);

        //Popunjavanje podataka
        NivoPlivanja nivo = new NivoPlivanja();
        nivo.setIdNivoPlivanja(1);

        u.setIme("Petar");
        u.setPrezime("Petrovic");
        u.setEmail("petar" + System.currentTimeMillis() + "@gmail.com");
        u.setNivoPlivanja(nivo);

        //Čuvanje već kreiranog učenika
        soZapamti.izvrsi(u, null);

        assertNotNull(u);
        assertTrue(u.getIdUcenik() > 0);
        assertEquals("Petar", u.getIme());
        assertEquals("Petrovic", u.getPrezime());
    }

    @Test(expected = Exception.class)
    public void saveNullTest() throws Exception {
        soZapamti.izvrsi(null, null);
    }

    @Test(expected = Exception.class)
    public void saveEmptyNameTest() throws Exception {
        //Kreiranje praznog učenika
        Ucenik u = new Ucenik();
        soKreiraj.izvrsi(u, null);

        assertNotNull(u);
        assertTrue(u.getIdUcenik() > 0);

        //Neispravni podaci
        NivoPlivanja nivo = new NivoPlivanja();
        nivo.setIdNivoPlivanja(1);

        u.setIme("");
        u.setPrezime("Petrovic");
        u.setEmail("petar.test@gmail.com");
        u.setNivoPlivanja(nivo);

        //Očekujem grešku
        soZapamti.izvrsi(u, null);
    }
}
