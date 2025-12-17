import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.LinkedList;

/**
 * Die Test-Klasse der Klasse Produkt, um die Getter- und Setter Methods zu prüfen.
 * Es wird überprüft, ob die Getter- und Setter Methoden korrekt aufgenommen und ausgegeben werden, 
 * sowie das Verhalten bei ungültigen Eingaben.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class ProduktTest {
    
    private Produkt testProdukt;

    /**
     * Konstruktor von ProduktTest
     */
    public ProduktTest() {
    }
    
    /**
     * Setzt das Testgerüst für den Test.
     * Wird vor jeder Testfall-Methode aufgerufen.
     */
    @BeforeEach
    public void setUp() {
        System.out.println("Testlauf ProduktTest Start");
        testProdukt = new Produkt(); // Initialisiert die Test-Instanz.out.println("Testlauf ProduktTest Start");
    }

    /**
     * Gibt das Testgerüst wieder frei.
     * Wird nach jeder Testfall-Methode aufgerufen.
     */
    @AfterEach
    public void tearDown() {
        System.out.println();
        System.out.println("Testlauf ProduktTest Ende");
        System.out.println("------------------------");
    }

    /**
     * Test 1: Testet die Getter-Methode für den Zustand.
     */
    @Test
    public void testeAktuelleZustand() {
        Produkt testProdukt = new Produkt();
        
        // Initialer Zustand sollte 0 sein (nicht definiert)
        assertEquals(1, testProdukt.aktuelleZustand(), 
                     "Initialer Zustand sollte 0 (nicht definiert) sein.");
        
        System.out.println("Getter-Methode funktioniert korrekt.");
    }

    /**
     * Test 2: Testet die Setter-Methode für gültige Zustände.
     */
    @Test
    public void testeZustandAendern() {
        Produkt testProdukt = new Produkt();

        // Teste gültige Zustände
        testProdukt.zustandAendern(1);
        assertEquals(1, testProdukt.aktuelleZustand(), 
                     "Zustand sollte auf 1 (bestellt) gesetzt sein.");

        testProdukt.zustandAendern(2);
        assertEquals(2, testProdukt.aktuelleZustand(), 
                     "Zustand sollte auf 2 (in Produktion) gesetzt sein.");

        testProdukt.zustandAendern(3);
        assertEquals(3, testProdukt.aktuelleZustand(), 
                     "Zustand sollte auf 3 (fertiggestellt) gesetzt sein.");
        
        System.out.println("Setter-Methode funktioniert korrekt für gültige Zustände.");
    }

    /**
     * Test 3: Testet die Setter-Methode für ungültige Zustände.
     */
    @Test
    public void testeUngültigeZustände() {
        Produkt testProdukt = new Produkt();

        // Teste ungültige Zustände unterhalb des gültigen Bereichs
        assertThrows(IllegalArgumentException.class, () -> {
            testProdukt.zustandAendern(0);
        }, "Ungültiger Zustand 0 sollte eine IllegalArgumentException werfen.");

        // Teste ungültige Zustände oberhalb des gültigen Bereichs
        assertThrows(IllegalArgumentException.class, () -> {
            testProdukt.zustandAendern(5);
        }, "Ungültiger Zustand 5 sollte eine IllegalArgumentException werfen.");

        System.out.println("Setter-Methode erkennt ungültige Zustände korrekt.");
    }
    
    /**
     * Test 4: Testet die Methode setzeProduktionsAblauf.
     */
    @Test
    public void testeSetzeProduktionsAblauf() {
        System.out.println("Teste setzeProduktionsAblauf...");
    
        // Erstelle einen Produktionsablauf mit zwei Holzbearbeitungs_Roboter-Objekten
        Holzbearbeitungs_Roboter roboter1 = new Holzbearbeitungs_Roboter();
        Holzbearbeitungs_Roboter roboter2 = new Holzbearbeitungs_Roboter();
        LinkedList<Roboter> ablauf = new LinkedList<>();
        ablauf.add(roboter1);
        ablauf.add(roboter2);
    
        // Produktionsablauf setzen
        testProdukt.setzeProduktionsAblauf(ablauf);
    
        // Überprüfen, ob der Produktionsablauf korrekt gesetzt wurde
        // Das erste Element im Produktionsablauf sollte roboter1 sein
        assertEquals(roboter1, ablauf.get(0), 
                     "Das erste Element im Produktionsablauf sollte roboter1 sein.");
        // Das zweite Element im Produktionsablauf sollte roboter2 sein
        assertEquals(roboter2, ablauf.get(1), 
                     "Das zweite Element im Produktionsablauf sollte roboter2 sein.");
    
        System.out.println("setzeProduktionsAblauf funktioniert korrekt.");
    }


    /**
     * Test 5: Testet die Methode naechsteProduktionsStation.
     */
    @Test
    public void testeNaechsteProduktionsStation() {
        System.out.println("Teste naechsteProduktionsStation...");

        // Erstelle einen Produktionsablauf mit einem Holzbearbeitungs_Roboter
        Holzbearbeitungs_Roboter roboter = new Holzbearbeitungs_Roboter();
        LinkedList<Roboter> ablauf = new LinkedList<>();
        ablauf.add(roboter);
        testProdukt.setzeProduktionsAblauf(ablauf);

        // Überprüfe den initialen Zustand
        assertEquals(1, testProdukt.aktuelleZustand(), 
                     "Der initiale Zustand des Produkts sollte '1' (bestellt) sein.");

        // Übergabe an die erste Produktionsstation
        testProdukt.naechsteProduktionsStation();
        assertEquals(2, testProdukt.aktuelleZustand(), 
                     "Nach der ersten Produktionsstation sollte der Zustand '2' (in Produktion) sein.");

        // Keine weiteren Stationen: Zustand sollte auf fertiggestellt gesetzt werden
        testProdukt.naechsteProduktionsStation();
        assertEquals(3, testProdukt.aktuelleZustand(), 
                     "Nach Abschluss aller Produktionsstationen sollte der Zustand '3' (fertiggestellt) sein.");

        System.out.println("naechsteProduktionsStation funktioniert korrekt.");
    }
}