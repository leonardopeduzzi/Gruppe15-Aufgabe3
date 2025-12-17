

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Die Test-Klasse der Klasse Standardtuer, um die Getter Methoden zu prüfen.
 * Es wird überprüft, ob die Getter-Methoden korrekt aufgenommen und ausgegeben werden.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class StandardtuerTest
{
    String nameTestClasse = "StandardtuerTest"; // Name der Testklasse
    
    /**
     * Konstruktor von StandardtuerTest
     */
    public StandardtuerTest() {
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
    public void testeStandardtuerGetters() {
        assertEquals(Standardtuer.getHolzeinheiten(), 2);
        assertEquals(Standardtuer.getSchrauben(), 10);
        assertEquals(Standardtuer.getFarbeinheiten(), 2);
        assertEquals(Standardtuer.getKartoneinheiten(), 1);
        assertEquals(Standardtuer.getProduktionsZeit(), 10);

        System.out.println("Getters von Standardtür erfolgreich");
    }

    @Test
    /**
     * Testet die Initialisierung und den Getter von der Oberklasse Produkt
     */
    public void testeProduktGetter() {

        Standardtuer testStandardtuer = new Standardtuer();
        assertEquals(testStandardtuer.aktuelleZustand(), 1);

        System.out.println("Test Produkt Getter und Initialisierung des Zustandes funktionieren.");

    }

    @Test
    /**
     * Testet den Setter von der Oberklasse Produkt
     */
    public void testeProduktSetter() {

        Standardtuer testStandardtuer = new Standardtuer();
        testStandardtuer.zustandAendern(2);
        assertEquals(testStandardtuer.aktuelleZustand(), 2);

        System.out.println("Test Produkt Setter funktioniert.");

    }
}
