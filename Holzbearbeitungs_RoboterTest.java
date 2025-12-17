
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test-Klasse für die Holzbearbeitungs_Roboter Klasse.
 * Es wird überprüft, ob der Roboter die Produkte korrekt bearbeitet und
 * den Zustand der Produkte entsprechend ändert.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */
public class Holzbearbeitungs_RoboterTest {

    private Holzbearbeitungs_Roboter roboter; // Instanz des zu testenden Roboters
    private Standardtuer standardtuer;       // Produkt: Standardtür
    private Premiumtuer premiumtuer;         // Produkt: Premiumtür

    /**
     * Setzt das Testgerüst für die Tests.
     * Diese Methode wird vor jeder Testfall-Methode ausgeführt.
     */
    @BeforeEach
    public void setUp() {
        System.out.println("Testlauf Holzbearbeitungs_Roboter gestartet.");
        roboter = new Holzbearbeitungs_Roboter();
        standardtuer = new Standardtuer();
        premiumtuer = new Premiumtuer();
    }

    /**
     * Gibt Ressourcen nach den Tests wieder frei.
     * Diese Methode wird nach jeder Testfall-Methode ausgeführt.
     */
    @AfterEach
    public void tearDown() {
        roboter.stopRoboter(); // Stoppt den Roboter nach jedem Test
        roboter = null;
        standardtuer = null;
        premiumtuer = null;
        System.out.println("Testlauf Holzbearbeitungs_Roboter beendet.");
        System.out.println("------------------------");
    }

    /**
     * Test 1: Testet die Bearbeitung einer Standardtür durch den Roboter.
     */
    @Test
    public void testBearbeiteStandardtuer() throws InterruptedException {
        System.out.println("Test: Bearbeitung einer Standardtür gestartet.");

        // Arrange
        roboter.fuegeProduktHinzu(standardtuer);

        // Act
        roboter.start();
        waitForProductCompletion(standardtuer);

        // Assert
        assertEquals(3, standardtuer.aktuelleZustand(), 
                     "Die Standardtür sollte nach der Bearbeitung den Zustand '3' haben.");
        System.out.println("Test: Bearbeitung einer Standardtür erfolgreich.");
    }

    /**
     * Test 2: Testet die Bearbeitung einer Premiumtür durch den Roboter.
     */
    @Test
    public void testBearbeitePremiumtuer() throws InterruptedException {
        System.out.println("Test: Bearbeitung einer Premiumtür gestartet.");

        // Arrange
        roboter.fuegeProduktHinzu(premiumtuer);

        // Act
        roboter.start();
        waitForProductCompletion(premiumtuer);

        // Assert
        assertEquals(3, premiumtuer.aktuelleZustand(), 
                     "Die Premiumtür sollte nach der Bearbeitung den Zustand '3' haben.");
        System.out.println("Test: Bearbeitung einer Premiumtür erfolgreich.");
    }

    /**
     * Test 3: Testet das Verhalten des Roboters bei einer leeren Warteschlange.
     */
    @Test
    public void testLeereWarteschlange() throws InterruptedException {
        System.out.println("Test: Verhalten bei leerer Warteschlange gestartet.");

        // Act
        roboter.start();
        Thread.sleep(500); // Kurz warten, um sicherzustellen, dass der Roboter weiterläuft

        // Assert
        assertTrue(roboter.isAlive(), "Der Roboter sollte bei leerer Warteschlange weiterlaufen.");
        System.out.println("Test: Verhalten bei leerer Warteschlange erfolgreich.");
    }

    /**
     * Hilfsmethode, um auf die Bearbeitung eines Produkts zu warten.
     * 
     * @param produkt Produkt auf das gewartet wird
     */
    private void waitForProductCompletion(Produkt produkt) throws InterruptedException {
        int retryCount = 10; // Maximale Anzahl von Überprüfungen
        while (produkt.aktuelleZustand() != 3 && retryCount > 0) {
            Thread.sleep(100); // Kurze Wartezeit, um Zustand zu prüfen
            retryCount--;
        }
    }
}
    
