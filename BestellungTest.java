
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

/**
 * Die Test-Klasse der Klasse Bestellung, um die Getter- und Setter Methods zu prüfen.
 * Es wird überprüft, ob die Getter- und Setter Methoden korrekt aufgenommen und ausgegeben werden.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class BestellungTest
{
    String nameTestClasse = "StandardtuerTest"; // Name der Testklasse
    
    /**
     * Konstruktor von BestellungTest
     */
    public BestellungTest() {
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
      * Test 1: Testet die Methode gibBestellBestaetigung().
      */
     public void testGibBestellBestaetigung() {
         Bestellung bestellung = new Bestellung(1,1,1);
         assertFalse(bestellung.gibBestellBestaetigung(), "Die Bestellung sollte initial nicht bestätigt sein.");
     }
 
     @Test
     /**
      * Test 2: Testet die Methode gibBeschaffungsZeit().
      */
     public void testGibBeschaffungsZeit() {
         Bestellung bestellung = new Bestellung(1,1,1);
         bestellung.setzeBeschaffungsZeit(5);
         assertEquals(5, bestellung.gibBeschaffungsZeit(), "Die Beschaffungszeit sollte 5 Tage betragen.");
     }
 
     @Test
     /**
      * Test 3: Testet die Methode gibBestellungsNr().
      */
     public void testGibBestellungsNr() {
         Bestellung bestellung = new Bestellung(1,1,1);
         assertEquals(1, bestellung.gibBestellungsNr(), "Die Bestellnummer sollte 1 sein.");
     }
 
     @Test
     /**
      * test 4: Testet die Methode gibAnzahlStandardTueren().
      */
     public void testGibAnzahlStandardTueren() {
         Bestellung bestellung = new Bestellung(1,1,1);
         assertEquals(1, bestellung.gibAnzahlStandardTueren(), "Die Anzahl der Standardtüren sollte hier 1 sein.");
     }
 
     @Test
     /**
      * test 5: Testet die Methode gibAnzahlPremiumTueren().
      */
     public void testGibAnzahlPremiumTueren() {
         Bestellung bestellung = new Bestellung(1,1,1);
         assertEquals(1, bestellung.gibAnzahlPremiumTueren(), "Die Anzahl der Premiumtüren sollte hier 1 sein.");
     }
 
     @Test
     /**
      * Test 6: Testet die Methode gibLieferzeit().
      */
     public void testGibLieferzeit() {
         Bestellung bestellung = new Bestellung(1,1,1);
         bestellung.setzeLieferzeit(7.5f);
         assertEquals(7.5f, bestellung.gibLieferzeit(), "Die Lieferzeit sollte 7,5 Tage betragen.");
     }
 
     
     @Test
     /**
     * Test 7: Testet die Methode liefereBestellteProdukte().
     * Überprüft, ob die korrekten Produkte zur Bestellung hinzugefügt wurden.
     */
     public void testLiefereBestellteProdukte() {
        Bestellung bestellung = new Bestellung(1, 1, 1);
    
        // Rufe die Liste der bestellten Produkte ab
        ArrayList<Produkt> produkte = bestellung.liefereBestellteProdukte();
        
        // Überprüfe die Größe der Liste
        assertEquals(2, produkte.size(), "Die Liste der Produkte sollte 2 Elemente enthalten.");
     }
     
     @Test
     /**
      * Test 8: Testet die Methode bestellungBestaetigen().
      */
     public void testBestellungBestaetigen() {
         Bestellung bestellung = new Bestellung(1,1,1);
         bestellung.bestellungBestaetigen();
         assertTrue(bestellung.gibBestellBestaetigung(), "Die Bestellung sollte bestätigt sein.");
     }
 
     @Test
     /**
      * Test 9: Testet die Methode setzeBeschaffungsZeit().
      */
     public void testSetzeBeschaffungsZeit() {
         Bestellung bestellung = new Bestellung(1,1,1);
         bestellung.setzeBeschaffungsZeit(10);
         assertEquals(10, bestellung.gibBeschaffungsZeit(), "Die Beschaffungszeit sollte 10 Tage betragen.");
     }
 
     @Test
     /**
      * Test 10: Testet die Methode setzeLieferzeit().
      */
     public void testSetzeLieferzeit() {
         Bestellung bestellung = new Bestellung(1,1,1);
         bestellung.setzeLieferzeit(3.0f);
         assertEquals(3.0f, bestellung.gibLieferzeit(), "Die Lieferzeit sollte 3 Tage betragen.");
     }
    
     @Test
     /**
      * Test 11: Testet die Methode gibAlleProdukteProduziert().
      * Überprüft, ob der Status einer Bestellung korrekt als nicht abgeschlossen zurückgegeben wird.
      */
     public void testGibAlleProdukteProduziert() {
         Bestellung bestellung = new Bestellung(1, 1, 1);
    
         // Sicherstellen, dass eine neue Bestellung nicht abgeschlossen ist
         assertFalse(bestellung.gibAlleProdukteProduziert(), "Die Bestellung sollte initial nicht abgeschlossen sein.");
     }
     
     @Test
     /**
      * Test 12: Testet die Methode setzeAlleProdukteProduziert().
      * Überprüft, ob der Status einer Bestellung korrekt auf abgeschlossen gesetzt werden kann.
      */
     public void testSetzeAlleProdukteProduziert() {
         Bestellung bestellung = new Bestellung(1, 1, 1);
    
         // Setze den Status auf abgeschlossen
         bestellung.setzeAlleProdukteProduziert();
    
         // Sicherstellen, dass die Bestellung jetzt als abgeschlossen markiert ist
         assertTrue(bestellung.gibAlleProdukteProduziert(), "Die Bestellung sollte nach dem Setzen auf abgeschlossen sein.");
     }

}
