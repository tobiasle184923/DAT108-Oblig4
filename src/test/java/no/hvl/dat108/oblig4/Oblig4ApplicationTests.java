package no.hvl.dat108.oblig4;

import no.hvl.dat108.oblig4.model.Deltager;
import no.hvl.dat108.oblig4.service.DeltagerService;
import no.hvl.dat108.oblig4.service.InnloggingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Oblig4ApplicationTests {

    @Autowired
    private DeltagerService deltagerService;

    @Autowired
    private InnloggingService innloggingService;

    @Test
    void contextLoads() {
        assertNotNull(deltagerService);
        assertNotNull(innloggingService);
    }

    @Test
    void testLeggTilNyDeltagerReturnererTrue(){
        Deltager nyDeltager = new Deltager("Test", "Testesen", "11111111", "M");
        boolean resultat = deltagerService.leggTilDeltager(nyDeltager);
        assertTrue(resultat, "Skal returnere true når en ny deltager legges til");
    }

    @Test
    void testLeggTilDeltagerMedEksisterendeMobilReturnererFalse(){
        //Bruker mitt eget telefonnummer som allerede er registrert
        Deltager duplikat = new Deltager("Duplikat", "Duplikatesen", "95088901", "K");
        boolean resultat =  deltagerService.leggTilDeltager(duplikat);
        assertFalse(resultat, "Skal returnere false når mobilnummer allerede eksisterer");
    }

    @Test
    void testErPåmeldtMedEksisterendeMobil() {
        //Bruker mitt eget telefonnummer som allerede er registrert
        assertTrue(deltagerService.erPåmeldt("95088901"), "Skal returnere true for eksisterende mobilnummer");
    }

    @Test
    void testErPåmeldtMedIkkeEksisterendeMobil() {
        assertFalse(deltagerService.erPåmeldt("00000000"), "Skal returnere false for ikke-eksisterende mobilnummer");
    }

}

