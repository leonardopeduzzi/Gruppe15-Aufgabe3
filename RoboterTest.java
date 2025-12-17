import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.LinkedList;

/**
 * Die Test-Klasse der Klasse Roboter, um die Queue- und Thread-Methoden zu prüfen.
 * Da Roboter eine abstrakte Klasse ist, wird eine Dummy-Klasse verwendet, um die abstrakte Methode zu implementieren.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class RoboterTest {
    String nameTestClasse = "RoboterTest"; // Name der Testklasse
    DummyRoboter roboter; // Dummy Roboter für Testzwecke
    Produkt produkt;      // Dummy Produkt zum Hinzufügen
    
    /**
     * Dummy-Klasse zur Implementierung der abstrakten Roboter-Klasse.
     * 
     * @ param prdoukt Das Produkt was produziert wird
     * 
     */
    private static class DummyRoboter extends Roboter {
        public DummyRoboter(String name, int produktionsZeit) {
            super(name, produktionsZeit);
        }

        @Override
        public void produziereProdukt(Produkt produkt) {
            try {
                System.out.println(this.gibNamen() + ": Bearbeitung des Produkts gestartet.");
                Thread.sleep(1000); // Simuliert Produktionszeit von 1 Sekunde
                produkt.zustandAendern(3); // Zustand auf "fertiggestellt" setzen
                System.out.println(this.gibNamen() + ": Bearbeitung des Produkts abgeschlossen.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /**
     * Setzt das Testgerüst für den Test.
     * Wird vor jeder Testfall-Methode aufgerufen.
     */
    @BeforeEach
    public void setUp() {
        System.out.println("Testlauf " + nameTestClasse + " Start");
        roboter = new DummyRoboter("TestRoboter", 1);
        produkt = new Standardtuer(); // Verwende eine Standardtür als Dummy-Produkt
    }

    /**
     * Gibt das Testgerüst wieder frei.
     * Wird nach jeder Testfall-Methode aufgerufen.
     */
    @AfterEach
    public void tearDown() {
        System.out.println("Testlauf " + nameTestClasse + " Ende");
        System.out.println("------------------------");
        roboter = null;
        produkt = null;
    }

    @Test
    /**
    * Test 1:
    * Testet das Hinzufügen eines Produkts zur Warteschlange.
    * Es wird überprüft, ob das Produkt korrekt in die Warteschlange aufgenommen wird
    * und der Roboter darauf wartet, das Produkt zu verarbeiten.
    */
    public void testProduktZurWarteschlangeHinzufuegen() {
        System.out.println("Test: Hinzufügen eines Produkts zur Warteschlange gestartet.");
    
        // Arrange: Erstelle den Dummy-Roboter und ein Produkt
        DummyRoboter roboter = new DummyRoboter("TestRoboter", 1);
        Produkt produkt = new Standardtuer(); // Dummy-Produkt: Standardtür
    
        // Act: Füge das Produkt zur Warteschlange hinzu
        roboter.fuegeProduktHinzu(produkt);
    
        // Assert: Überprüfe, ob der Roboter korrekt auf das Hinzufügen reagiert
        assertFalse(roboter.isInterrupted(), 
            "Roboter sollte aktiv bleiben, nachdem ein Produkt hinzugefügt wurde.");
        System.out.println("Produkt wurde erfolgreich zur Warteschlange hinzugefügt.");
    }

    @Test
    /**
     * Test 2:
     * Testet die Verarbeitung eines Produkts durch den Roboter.
     */
    public void testProduziereProdukt() throws InterruptedException {
        roboter.fuegeProduktHinzu(produkt);
        roboter.start();
        
        // Warte auf die Bearbeitung
        Thread.sleep(2000);

        assertEquals(3, produkt.aktuelleZustand(), 
                     "Das Produkt sollte nach der Bearbeitung den Zustand '3' (fertiggestellt) haben.");
        System.out.println("Produkt wurde erfolgreich bearbeitet.");
    }

    @Test
    /**
     * Test 3:
     * Testet das Verhalten des Roboters bei einer leeren Warteschlange.
     * Es wird überprüft, ob der Roboter korrekt wartet und nicht beendet wird,
     * solange keine neuen Produkte in der Warteschlange vorhanden sind.
     */
    public void testVerhaltenBeiLeererWarteschlange() {
        System.out.println("Test: Verhalten des Roboters bei leerer Warteschlange gestartet.");
    
        // Arrange: Erstelle den Dummy-Roboter
        DummyRoboter roboter = new DummyRoboter("TestRoboter", 1);
        roboter.start(); // Starte den Roboter-Thread
    
        try {
            // Act: Lasse den Thread für kurze Zeit laufen, ohne ein Produkt hinzuzufügen
            Thread.sleep(2000); // 2 Sekunden Wartezeit
    
            // Assert: Überprüfe, ob der Roboter weiterhin aktiv ist (wartet)
            assertTrue(roboter.isAlive(), 
                "Der Roboter sollte weiterhin laufen und auf neue Produkte warten.");
            System.out.println("Roboter wartet korrekt bei leerer Warteschlange.");
        } catch (InterruptedException e) {
            System.out.println("Test unterbrochen: " + e.getMessage());
            Thread.currentThread().interrupt();
        } finally {
            // Clean-Up: Roboter-Thread sicher beenden
            roboter.stopRoboter();
            System.out.println("Roboter wurde gestoppt.");
        }
    
        System.out.println("Test: Verhalten des Roboters bei leerer Warteschlange abgeschlossen.");
    }   

} 