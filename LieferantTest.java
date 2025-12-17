
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Die Test-Klasse der Klasse Lieferant, um die eine Methode zu prüfen.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */
public class LieferantTest
{
    String nameTestClasse = "LieferantTest"; // Name der Testklasse
    private Lieferant lieferant;
    
    /**
     * Konstruktor von StandardtuerTest
     */
    public LieferantTest() {
    }

    /**
     * Setzt das Testgerüst für den Test.
     * Wird vor jeder Testfall-Methode aufgerufen.
     */
    @BeforeEach
    public void setUp() {
        System.out.println("Testlauf " + nameTestClasse + " Start");
        System.out.println();
        lieferant = new Lieferant();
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
        lieferant = null; // Setzt die Lieferant-Instanz zurück
    }
    
      /**
     * Testet die Methode wareBestellen mit typischen positiven Eingabewerten.
     * Stellt sicher, dass die Methode true zurückgibt, wenn die Bestellung erfolgreich ist.
     */
    @Test
    public void testWareBestellen()
    {
        boolean result = lieferant.wareBestellen(10, 20, 5, 15, 8);
        assertTrue(result, "Die Methode sollte true zurückgeben, wenn die Bestellung erfolgreich war.");
    }

    /**
     * Testet, ob eine Lieferung nach Ablauf der Verzögerung abgeschlossen wird.
     */
    @Test
    public void testLieferungAbgeschlossen() throws InterruptedException {
        // Kürzere Verzögerung, damit der Test zügig läuft
        lieferant = new Lieferant(200);
        assertTrue(lieferant.wareBestellen(1, 1, 1, 1, 1));
        assertTrue(lieferant.istLieferungInBearbeitung());

        lieferant.warteAufLieferungAbschluss();

        assertFalse(lieferant.istLieferungInBearbeitung(), "Nach der Verzögerung sollte die Lieferung abgeschlossen sein.");
    }

}
