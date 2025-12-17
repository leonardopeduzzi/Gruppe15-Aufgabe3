import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedList;

/**
 * Die Test-Klasse der Klasse Produktions_Manager.
 * Diese Klasse überprüft die Hauptfunktionen des Produktions-Managers:
 * 
 * 1. Hinzufügen von Bestellungen zur Warteschlange.
 * 2. Starten und Verarbeiten der Produktion.
 * 3. Verhalten bei leerer Bestellwarteschlange.
 * 
 * Der Produktions_Manager arbeitet als Thread und verarbeitet Bestellungen,
 * indem er die Produkte der Bestellungen an Roboter delegiert, die die Produkte
 * bearbeiten und den Zustand der Produkte auf "fertiggestellt" (3) setzen.
 * 
 * @author Gruppe 15
 * @version 17.12.2025
 */
public class Produktions_ManagerTest {

    private Produktions_Manager manager;  // Instanz des Produktions-Managers
    private Bestellung bestellung1;       // Testbestellung 1
    private Bestellung bestellung2;       // Testbestellung 2

    /**
     * Setzt das Testgerüst für jeden Testfall neu auf.
     * Diese Methode wird vor jeder Testfall-Methode automatisch ausgeführt.
     */
    @BeforeEach
    public void setUp() {
        System.out.println("Testlauf Produktions_ManagerTest Start");
        manager = new Produktions_Manager(); // Erstelle eine neue Instanz des Produktions-Managers
        bestellung1 = new Bestellung(1, 1, 1); // Bestellung mit 1 Standardtüren und 1 Premiumtür
        bestellung2 = new Bestellung(1, 1, 1); // Bestellung mit 1 Standardtür und 1 Premiumtüren
    }

    /**
     * Gibt das Testgerüst nach jedem Testfall wieder frei.
     * Diese Methode wird nach jeder Testfall-Methode automatisch ausgeführt.
     */
    @AfterEach
    public void tearDown() {
        System.out.println("Testlauf Produktions_ManagerTest Ende");
        System.out.println("------------------------");
        manager.stopManager(); // Stoppe den Manager-Thread
        manager = null;
        bestellung1 = null;
        bestellung2 = null;
    }

    /**
     * Test 1: Testet das Hinzufügen von Bestellungen zur Warteschlange des Produktions-Managers.
     * Es wird geprüft, ob die Bestellungen korrekt zur Warteschlange hinzugefügt werden.
     */
    @Test
    public void testBestellungHinzufuegen() {
        System.out.println("Test: Hinzufügen von Bestellungen gestartet.");

        // Füge Bestellungen hinzu
        manager.fuegeZuVerarbeitendeBestellungenHinzu(bestellung1);
        manager.fuegeZuVerarbeitendeBestellungenHinzu(bestellung2);

        // Überprüfe die Warteschlange des Managers
        assertEquals(2, manager.getZuVerarbeitendeBestellungenSize(),
                "Es sollten zwei Bestellungen in der Warteschlange sein.");

        System.out.println("Test: Hinzufügen von Bestellungen erfolgreich.");
    }

    /**
     * Test 2: Testet das Starten und Abschließen der Produktion durch den Produktions-Manager.
     * Es wird geprüft, ob die Produkte der Bestellungen nach der Verarbeitung den
     * Zustand "fertiggestellt" (3) erreichen.
     */
    @Test
    public void testProduktionVerarbeiten() throws InterruptedException {
        System.out.println("Test: Produktion von Bestellungen gestartet.");

        // Füge Bestellungen hinzu
        manager.fuegeZuVerarbeitendeBestellungenHinzu(bestellung1);
        manager.fuegeZuVerarbeitendeBestellungenHinzu(bestellung2);

        // Starte den Produktions-Manager-Thread
        manager.start();

        // Warte ausreichend lange, um die Produktion zu simulieren
        Thread.sleep(10000); // 10 Sekunden Wartezeit

        // Überprüfe, ob alle Produkte der ersten Bestellung fertiggestellt sind
        for (Produkt produkt : bestellung1.liefereBestellteProdukte()) {
            assertEquals(3, produkt.aktuelleZustand(),
                    "Die Produkte der ersten Bestellung sollten den Zustand 3 (fertiggestellt) haben.");
        }

        // Überprüfe, ob alle Produkte der zweiten Bestellung fertiggestellt sind
        for (Produkt produkt : bestellung2.liefereBestellteProdukte()) {
            assertEquals(3, produkt.aktuelleZustand(),
                    "Die Produkte der zweiten Bestellung sollten den Zustand 3 (fertiggestellt) haben.");
        }

        System.out.println("Test: Produktion von Bestellungen erfolgreich abgeschlossen.");
    }

    /**
     * Test 3: Testet das Verhalten des Produktions-Managers bei einer leeren Warteschlange.
     * Es wird geprüft, ob der Manager korrekt wartet und nicht vorzeitig beendet wird.
     */
    @Test
    public void testLeereBestellWarteschlange() throws InterruptedException {
        System.out.println("Test: Verhalten bei leerer Warteschlange gestartet.");

        // Starte den Produktions-Manager ohne Bestellungen hinzuzufügen
        manager.start();

        // Warte kurz und überprüfe, ob der Manager korrekt weiterläuft
        Thread.sleep(10000); // 10 Sekunden Wartezeit

        assertTrue(manager.isAlive(), 
            "Der Produktions_Manager sollte weiterlaufen und auf neue Bestellungen warten.");

        System.out.println("Test: Verhalten bei leerer Warteschlange erfolgreich.");
    }
}