
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

/**
 * Die Test-Klasse der Klasse Lager, um die Getter-, Setter- und Funktions-Methoden zu prüfen.
 * Es wird überprüft, ob die Methoden korrekt arbeiten und die erwarteten Werte zurückgeben.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */
public class LagerTest {
    String nameTestClasse = "LagerTest"; // Name der Testklasse
    Lager lager;
    Lieferant lieferant;
    ArrayList<Bestellung> bestellungen;

    /**
     * Konstruktor von LagerTest
     */
    public LagerTest() {
    }

    /**
     * Setzt das Testgerüst für den Test.
     * Wird vor jeder Testfall-Methode aufgerufen.
     */
    @BeforeEach
    public void setUp() {
        System.out.println("Testlauf " + nameTestClasse + " Start");
        System.out.println();

        lager = new Lager();
        lieferant = new Lieferant();
        bestellungen = new ArrayList<>();
    }

    /**
     * Gibt das Testgerüst wieder frei.
     * Wird nach jeder Testfall-Methode aufgerufen.
     */
    @AfterEach
    public void tearDown() {
        System.out.println();
        System.out.println("Testlauf " + nameTestClasse + " Ende");
        System.out.println("------------------------");
    }

    @Test
    /**
     * Test 1: Testet die Methode gibBeschaffungsZeit() für einzelne Bestellungen.
     */
    public void testGibBeschaffungsZeit() {
        
        Bestellung kleineBestellung = new Bestellung(5, 10, 1); // Innerhalb des Limits
        
        ArrayList<Bestellung> bestellungen = new ArrayList<>();
        bestellungen.add(kleineBestellung);
        
        assertEquals(0, lager.gibBeschaffungsZeit(bestellungen), 
                     "Die Beschaffungszeit sollte 0 Tage betragen, da das Limit nicht überschritten wird.");
        
        bestellungen.add(kleineBestellung);
        Bestellung grosseBestellung = new Bestellung(10, 15, 2); // Insgesamt nun über dem Limit
        assertEquals(2, lager.gibBeschaffungsZeit(bestellungen), 
                     "Die Beschaffungszeit sollte 2 Tage betragen, da das Limit überschritten wird.");
    }

    @Test
    /**
     * Test 2: Testet die Methode lagerAuffuellen().
     */
    public void testLagerAuffuellen() {
        Bestellung bestellung = new Bestellung(1, 1, 1);
        bestellungen.add(bestellung);

        lager.lagerAuffuellen(bestellungen);

        // Überprüfe, ob Materialien korrekt aufgefüllt wurden
        assertTrue(lieferant.wareBestellen(6, 15, 3, 6, 5), 
            "Durch eine Lagerauffüllung nach einer Bestellung von 1 Standardtür und 1 Premiumtür sollten 6 Holzeinheiten, 15 Schrauben, " +
            "7 Farbeinheiten, 6 Kartoneinheiten und 5 Glaseinheiten nachgefragt werden.");
    }

    @Test
    /**
     * Test 3: Testet die Methode lagerBestandAusgeben().
     */
    public void testLagerBestandAusgeben() {
        
        lager.lagerBestandAusgeben();
    
        // Überprüfe, ob der Lagerbestand korrekt berechnet wird
        assertEquals(1000, lager.gibVorhandeneHolzeinheiten(), 
            "Es sollten 994 Holzeinheiten im Lager verbleiben.");
        assertEquals(5000, lager.gibVorhandeneSchrauben(), 
            "Es sollten 4985 Schrauben im Lager verbleiben.");
        assertEquals(1000, lager.gibVorhandeneFarbeinheiten(), 
            "Es sollten 997 Farbeinheiten im Lager verbleiben.");
        assertEquals(1000, lager.gibVorhandeneKartoneinheiten(), 
            "Es sollten 994 Kartoneinheiten im Lager verbleiben.");
        assertEquals(100, lager.gibVorhandeneGlaseinheiten(), 
            "Es sollten 95 Glaseinheiten im Lager verbleiben.");
    }
    
    @Test
    /**
     * Test 4: Testet die Funktion der Getter-Methoden
     */
    public void testeLagerGetters() {
        assertEquals(lager.gibVorhandeneHolzeinheiten(), 1000);
        assertEquals(lager.gibVorhandeneSchrauben(), 5000);
        assertEquals(lager.gibVorhandeneFarbeinheiten(), 1000);
        assertEquals(lager.gibVorhandeneKartoneinheiten(), 1000);
        assertEquals(lager.gibVorhandeneGlaseinheiten(), 100);

        System.out.println("Getters von Lager initial erfolgreich");
    }
}
