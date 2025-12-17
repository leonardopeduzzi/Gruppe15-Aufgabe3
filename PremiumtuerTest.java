

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Die Test-Klasse der Klasse Premiumtuer, um die Getter Methoden zu prüfen.
 * Es wird überprüft, ob die Getter-Methoden korrekt aufgenommen und ausgegeben werden.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class PremiumtuerTest
{
    String nameTestClasse = "PremiumtuerTest"; // Name der Testklasse

    /**
     * Konstruktor von PremiumtuerTest
     */
    public PremiumtuerTest() {
    }

    /**
     * Setzt das Testgerüst für den Test.
     * Wird vor jeder Testfall-Methode aufgerufen.
     */
    @BeforeEach
    public void setUp() {
        System.out.println("Testlauf " + nameTestClasse + " Start");
        System.out.println();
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
     * Testet die Funktion der Getter-Methoden
     */
    public void testePremiumtuerGetters() {
        assertEquals(Premiumtuer.getHolzeinheiten(), 4);
        assertEquals(Premiumtuer.getSchrauben(), 5);
        assertEquals(Premiumtuer.getGlaseinheiten(), 5);
        assertEquals(Premiumtuer.getFarbeinheiten(), 1);
        assertEquals(Premiumtuer.getKartoneinheiten(), 5);
        assertEquals(Premiumtuer.getProduktionsZeit(), 30);

        System.out.println("Getters von Premiumtür erfolgreich");
    }

    @Test
    /**
     * Testet die Initialisierung und den Getter von der Oberklasse Produkt
     */
    public void testeProduktGetter() {

        Premiumtuer testPremiumtuer = new Premiumtuer();
        assertEquals(testPremiumtuer.aktuelleZustand(), 1);

        System.out.println("Test Produkt Getter und Initialisierung des Zustandes funktionieren.");

    }

    @Test
    /**
     * Testet den Setter von der Oberklasse Produkt
     */
    public void testeProduktSetter() {

        Premiumtuer testPremiumtuer = new Premiumtuer();
        testPremiumtuer.zustandAendern(2);
        assertEquals(testPremiumtuer.aktuelleZustand(), 2);

        System.out.println("Test Produkt Setter funktioniert.");

    }
}
