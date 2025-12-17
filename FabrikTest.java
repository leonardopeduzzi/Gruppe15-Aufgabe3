
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Die Test-Klasse der Klasse Fabrik, um Bestellungen aufzugeben und auszugeben.
 * Es wird überprüft, ob Bestellungen korrekt aufgenommen und ausgegeben werden, 
 * sowie das Verhalten, wenn keine Bestellungen vorhanden sind.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class FabrikTest {
    
    // Globale Fabrik-Instanz, die vor jedem Test neu instanziert wird
    private Fabrik fabrik;
    private Lieferant lieferant;
    private Lager lager;

    /**
     * Setzt das Testgerüst für den Test.
     * Wird vor jeder Testfall-Methode aufgerufen.
     */
    @BeforeEach
    public void setUp() {
        fabrik = new Fabrik();  // Initialisiert die Fabrik vor jedem Test neu
        lieferant = new Lieferant(); // Initialisiert den Lieferanten vor jedem Test neu
        lager = new Lager(); // Initialisiert das Lager vor jedem Test neu
    }

    /**
     * Gibt das Testgerüst wieder frei.
     * Wird nach jeder Testfall-Methode aufgerufen.
     */
    @AfterEach
    public void tearDown() {
        fabrik = null;  // Gibt die Fabrik-Instanz nach jedem Test frei
    }

    /**
     * Test 1: Testet das Aufgeben und Ausgeben von mehreren verschiedenen Bestellungen und stellt sicher, dass diese richtig aufgenommen wurden.
     */
    @Test
    public void testBestellungAufgebenUndAusgeben() {
        // Verschiedene Bestellungen aufgeben
        fabrik.bestellungAufgeben(5, 2);
        fabrik.bestellungAufgeben(10, 3);
        fabrik.bestellungAufgeben(15, 0);
        fabrik.bestellungAufgeben(0, 5);
    
        // Überprüfung der Anzahl der Bestellungen   
        assertEquals(4, fabrik.getBestellungen().size(), "Die Anzahl der Bestellungen stimmt nicht.");
        
        // Überprüfung der Details der ersten Bestellung
        assertEquals(5, fabrik.getBestellungen().get(0).gibAnzahlStandardTueren(), "Die erste Bestellung sollte 5 Standardtüren haben.");
        assertEquals(2, fabrik.getBestellungen().get(0).gibAnzahlPremiumTueren(), "Die erste Bestellung sollte 2 Premiumtüren haben.");
        
        fabrik.bestellungenAusgeben();    
    }

    /**
     * Test 2: Testet die Ausgabe von Bestellungen, bevor Bestellungen aufgegeben werden.
     * Es wird sichergestellt, dass das System korrekt reagiert, wenn keine Bestellungen vorhanden sind 
     * und danach eine Bestellung hinzugefügt wird.
     */
    @Test
    public void testErstBestellungenAusgebenDannAufgeben() {
        fabrik.bestellungenAusgeben(); // Ausgabe ohne Bestellungen
        assertEquals(0, fabrik.getBestellungen().size(), "Es sollten keine Bestellungen vorhanden sein.");

        fabrik.bestellungAufgeben(0, 3); // Bestellung aufgeben
        assertEquals(1, fabrik.getBestellungen().size(), "Es sollte eine Bestellung vorhanden sein.");
        assertEquals(3, fabrik.getBestellungen().get(0).gibAnzahlPremiumTueren(), "Die Bestellung mit 3 Premiumtüren stimmt nicht.");
    }

    /**
     * Test 3: Eine negative Anzahl Standardtüren darf nicht akzeptiert werden.
     */
    @Test
    public void testNegativeAnzahlStandardTueren() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Bestellung(-1, 2, 1);
        }, "Negative Anzahl an Standardtüren sollte nicht erlaubt sein.");
    }

    /**
     * Test 4: Eine negative Anzahl Premiumtüren darf nicht akzeptiert werden.
     */
    @Test
    public void testNegativeAnzahlPremiumTueren() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Bestellung(1, -2, 1);
        }, "Negative Anzahl an Premiumtüren sollte nicht erlaubt sein.");
    }

    /**
     * Test 5: Eine Null-Bestellung (0 Standardtüren und 0 Premiumtüren) darf nicht akzeptiert werden.
     */
    @Test
    public void testNullBestellung() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Bestellung(0, 0, 1);
        }, "Eine Bestellung mit 0 Standardtüren und 0 Premiumtüren sollte nicht akzeptiert werden.");
    }

    /**
     * Test 6: Die Bestellnummer muss sich korrekt inkrementieren.
     */
    @Test
    public void testBestellnummerInkrement() {
        fabrik.bestellungAufgeben(2, 3);
        fabrik.bestellungAufgeben(1, 1);
        assertEquals(2, fabrik.getBestellungen().get(1).gibBestellungsNr(), "Bestellnummer sollte korrekt inkrementiert werden.");
    }

    /**
     * Test 7: Eine leere Bestellliste muss korrekt ausgegeben werden.
     */
    @Test
    public void testLeereBestellListe() {
        assertEquals(0, fabrik.getBestellungen().size(), "Die Liste der Bestellungen sollte leer sein, wenn keine Bestellungen existieren.");
    }

    /**
     * Test 8: Es darf nicht mehr als eine realistische maximale Anzahl von Türen (wir haben uns für 1000 entschieden) bestellt werden.
     */
    @Test
    public void testMaxAnzahlTueren() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Bestellung(2000, 2000, 1);
        }, "Bestellungen mit einer unvernünftig hohen Anzahl von Türen sollten nicht akzeptiert werden.");
    }

    /**
     * Test 9: Ungültige Bestellnummern (negativ) müssen geprüft werden.
     */
    @Test
    public void testNegativeBestellnummer() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Bestellung(5, 5, -1);  // Negative Bestellnummer
        }, "Eine Bestellung mit negativer Bestellnummer sollte nicht akzeptiert werden.");
    }

    /**
     * Test 10: Ungültige Bestellnummern (0) müssen geprüft werden.
     */
    @Test
    public void testBestellnummerNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Bestellung(5, 5, 0);  // Bestellnummer 0
        }, "Eine Bestellung mit Bestellnummer 0 sollte nicht akzeptiert werden.");
    }
    
    /**
     * Test 11: Bestellungsüberschreitung. Überprüft, dass auch eine grosse Anzahl an Bestellungen richtig aufgenommen wird.
     */
    @Test
    public void testVieleBestellungen() {
        // 10 Bestellungen hinzufügen
        for (int i = 0; i < 10; i++) {
            fabrik.bestellungAufgeben(1, 1);
        }
    
        // Überprüfen, dass alle Bestellungen hinzugefügt wurden
        assertEquals(10, fabrik.getBestellungen().size(), "Es sollten 10 Bestellungen in der Liste sein.");
    }

    /**
     * Test 12: Gültige Bestellungen sollen automatisch bestätigt werden.
     */
    @Test
    public void testBestellungBestaetigen() {
        // Erste Bestellung aufgeben und bestätigen
        fabrik.bestellungAufgeben(2, 2);
        Bestellung ersteBestellung = fabrik.getBestellungen().get(0);
    
        // Sicherstellen, dass die erste Bestellung bestätigt wurde
        assertTrue(ersteBestellung.gibBestellBestaetigung(), 
            "Die erste Bestellung sollte bestätigt sein.");
    }
    
    /**
     * Test 13: Die Beschaffungszeit muss korrekt gesetzt werden können.
     */
    @Test
    public void testBeschaffungszeitRichtigSetzen() {
        fabrik.bestellungAufgeben(2, 2);
    
        Bestellung bestellung = fabrik.getBestellungen().get(0);
        bestellung.setzeBeschaffungsZeit(10);  // Beschaffungszeit setzen
    
        assertEquals(10, bestellung.gibBeschaffungsZeit(), "Die Beschaffungszeit sollte jetzt 10 betragen.");
        }
        
    /**
     * Test 14: Überprüft die Berechnung der Beschaffungszeit.
     */
    @Test
    public void testBerechnungBeschaffungszeit() {
        Bestellung bestellung = new Bestellung(500, 21, 1);
        
        ArrayList<Bestellung> bestellungen = new ArrayList<>();
        bestellungen.add(bestellung);
        
        assertEquals(2, lager.gibBeschaffungsZeit(bestellungen), 
            "Die Beschaffungszeit sollte korrekt auf 2 Tage berechnet werden.");
    }
    
    /**
     * Test 15: Überprüft die Berechnung der Lieferzeit.
     */
    @Test
    public void testBerechnungLieferzeit() {
        fabrik.bestellungAufgeben(10, 5); // Bestellung mit Produktionszeit und Beschaffungszeit
        Bestellung bestellung = fabrik.getBestellungen().get(0);
    
        // Erwartete Lieferzeit:
        // Produktionszeit: 10*Standardtuer.getProduktionsZeit() + 5*Premiumtuer.getProduktionsZeit()
        // Umrechnung in Tage + Beschaffungszeit (0) + Standardlieferzeit (1 Tag) + 60 Minuten Umkonfigurierungszeit
        float erwarteteLieferzeit = (10 * Standardtuer.getProduktionsZeit() + 5 * Premiumtuer.getProduktionsZeit() + 60.0f) 
                                    / (60.0f * 24.0f) + 1.0f;
    
        assertEquals(erwarteteLieferzeit, bestellung.gibLieferzeit(), 0.01, 
            "Die Lieferzeit sollte korrekt berechnet werden.");
    }
    
    /**
     * Test 16: Überprüft das Setzen der Lieferzeit.
     */
    @Test
    public void testSetzeLieferzeit() {
        fabrik.bestellungAufgeben(5, 3); // Bestellung aufgeben
        Bestellung bestellung = fabrik.getBestellungen().get(0);
    
        // Setze die Lieferzeit auf einen neuen Wert
        bestellung.setzeLieferzeit(5.5f);
        assertEquals(5.5f, bestellung.gibLieferzeit(), 
            "Die Lieferzeit sollte korrekt auf 5.5 Tage gesetzt werden.");
    }
    
    /**
     * Test 17: Überprüft die Lagerauffüllung.
     */
    @Test
    public void testLagerAuffuellen() {
        // Bestellung aufgeben, die den Lagerbestand stark genug verringert, dass das Lager aufgefüllt werden muss
        fabrik.bestellungAufgeben(10, 21);
    
        // Überprüfen, ob das Lager wieder aufgefüllt wurde
        assertTrue(lieferant.wareBestellen(280, 1100, 220, 200, 100), 
            "Durch eine Lagerauffüllung nach einer Bestellung von 100 Standardtüren und 20 Premiumtüren sollten 300 Holzeinheiten, " +
            "1100 Schrauben, 220 Farbeinheiten, 200 Kartoneinheiten und 100 Glaseinheiten nachgefragt werden.");
        assertEquals(1000, fabrik.lager.gibVorhandeneHolzeinheiten(), 
            "Das Lager sollte nach der Auffüllung wieder volle Holzeinheiten haben.");
        assertEquals(5000, fabrik.lager.gibVorhandeneSchrauben(), 
            "Das Lager sollte nach der Auffüllung wieder volle Schrauben haben.");
        assertEquals(1000, fabrik.lager.gibVorhandeneFarbeinheiten(), 
            "Das Lager sollte nach der Auffüllung wieder volle Farbeinheiten haben.");
        assertEquals(1000, fabrik.lager.gibVorhandeneKartoneinheiten(), 
            "Das Lager sollte nach der Auffüllung wieder volle Kartoneinheiten haben.");
        assertEquals(100, fabrik.lager.gibVorhandeneGlaseinheiten(), 
            "Das Lager sollte nach der Auffüllung wieder volle Glaseinheiten haben.");
    }
    
    /**
     * Test 18: Überprüft die Lagerbestand-Ausgabe.
     */
    @Test
    public void testLagerBestandAusgeben() {
        // Überprüfen, ob der Lagerbestand korrekt ausgegeben wird
        assertEquals(1000, fabrik.lager.gibVorhandeneHolzeinheiten(), 
            "Der Lagerbestand an Holzeinheiten sollte korrekt berechnet werden.");
        assertEquals(5000, fabrik.lager.gibVorhandeneSchrauben(), 
            "Der Lagerbestand an Schrauben sollte korrekt berechnet werden.");
        assertEquals(1000, fabrik.lager.gibVorhandeneFarbeinheiten(), 
            "Der Lagerbestand an Farbeinheiten sollte korrekt berechnet werden.");
        assertEquals(1000, fabrik.lager.gibVorhandeneKartoneinheiten(), 
            "Der Lagerbestand an Kartoneinheiten sollte korrekt berechnet werden.");
        assertEquals(100, fabrik.lager.gibVorhandeneGlaseinheiten(), 
            "Der Lagerbestand an Glaseinheiten sollte korrekt berechnet werden.");
    }
    
    /**
     * Test 19: Testet, dass der gesamte in Abgabe 2 neu implementierte Code flüssig funktioniert
     */
    @Test
    public void testeLagerlogik() {
        
        // Genügende Materialien auf Lager (bei 2 StandardT und 5 PremiumT der Fall)

        fabrik.bestellungAufgeben(2, 5);

        Bestellung ersteBestellung = fabrik.getBestellungen().get(0);

        // Kontrolle der Beschaffungszeit
        ArrayList<Bestellung> bestellungen = new ArrayList<>();
        bestellungen.add(ersteBestellung);
        
        assertEquals(fabrik.getLager().gibBeschaffungsZeit(bestellungen), 0);

        // Kontrolle, dass das Lager nicht aufgefüllt wird
        assertEquals(fabrik.getLagerAuffuellungen(), 0);

        // Kontrolle der Lieferzeit
        assertEquals(Math.round(ersteBestellung.gibLieferzeit() * 100) / 100f, 1.16f); 
        
        // Kontrolle, dass Bestellung bestätigt wird
        assertTrue(ersteBestellung.gibBestellBestaetigung());

        /// Ungenügende Materialien auf Lager nach der zweiten Bestellung (zu wenig Glas)
        fabrik.bestellungAufgeben(0, 21);

        Bestellung zweiteBestellung = fabrik.getBestellungen().get(1);
        
        bestellungen.add(zweiteBestellung);

        // Kontrolle der Beschaffungszeit
        assertEquals(fabrik.getLager().gibBeschaffungsZeit(bestellungen), 2);

        // Kontrolle, dass das Lager aufgefüllt wird
        assertEquals(fabrik.getLagerAuffuellungen(), 1);

        // Kontrolle der Lieferzeit
        assertEquals(Math.round(zweiteBestellung.gibLieferzeit() * 100) / 100f, 3.44f); 
        // Kontrolle, dass Bestellung bestätigt wird
        assertTrue(zweiteBestellung.gibBestellBestaetigung());
        
        System.out.println(
                "Test für Abgabe 2 angepasste Methode bestellungAufgeben()");
    }

    /**
     * Test 20: Überprüft, ob die Materialien korrekt geliefert werden (Simulation von 2 Tagen Wartezeit durch den Lieferanten).
     */
    @Test
    public void testLieferungErstNachBestimmterZeit() {
                
        // Starte die Zeitmessung
        long startZeit = System.currentTimeMillis();
    
        // Leere das Lager durch eine große Bestellung, wodurch das Lager automatisch aufgefüllt werden sollte
        fabrik.bestellungAufgeben(0, 21); 
        
        // Ende der Zeitmessung
        long endZeit = System.currentTimeMillis();
    
        // Berechne die verstrichene Zeit in Sekunden
        long verstricheneZeit = (endZeit - startZeit) / 1000;
    
        // Überprüfe, ob die verstrichene Zeit genau 48 Sekunden beträgt
        assertEquals(48, verstricheneZeit, 
        "Die Methode lagerAuffuellen() hat nicht exakt 48 Sekunden benötigt. Verstrichene Zeit: " + verstricheneZeit + " Sekunden.");
        
    }
        
    /**
     * Test 21: Überprüft die Funktionalität des Produktionsmanagers (Bestellungen werden verarbeitet und abgeschlossen).
     */
    @Test
    public void testProduktionsManagerIntegration() throws InterruptedException {
        System.out.println("Test: Produktions_Manager Integration gestartet.");
    
        // Arrange: aufsetzen des Produktions_Manager
        Produktions_Manager manager = new Produktions_Manager();
    
        // Bestellungen hinzufügen
        fabrik.bestellungAufgeben(2, 1); // 2 Standardtüren, 1 Premiumtür
        fabrik.bestellungAufgeben(1, 2); // 1 Standardtür, 2 Premiumtüren
    
        // Alle Bestellungen abrufen
        ArrayList<Bestellung> bestellungen = fabrik.getBestellungen();
    
        // Simuliere das Hinzufügen von Bestellungen zum Produktions_Manager
        for (Bestellung bestellung : bestellungen) {
            manager.fuegeZuVerarbeitendeBestellungenHinzu(bestellung);
        }
    
        // Start des Produktions_Manager
        manager.start();
    
        // Lasse genügend Zeit für den manager um die Anfrage zu bearbeiten
        Thread.sleep(5000); // 5 Sekunden um die produktionszeit zu simulieren
    
        // Verifiziere, dass alle Produkte hergestellt wurden
        for (Bestellung bestellung : bestellungen) {
            for (Produkt produkt : bestellung.liefereBestellteProdukte()) {
                assertEquals(3, produkt.aktuelleZustand(), 
                    "Produktzustand sollte 3 (fertiggestellt) sein.");
            }
        }
    
        System.out.println("Test: Produktions_Manager Integration erfolgreich abgeschlossen.");
    }
    
    /**
     * Test 22: Überprüft die Funktionalität des Holzbearbeitungsroboters.
     */
    @Test
    public void testHolzbearbeitungsRoboter() {
        Holzbearbeitungs_Roboter roboter = new Holzbearbeitungs_Roboter();
        roboter.start();

        // Erstelle ein Produkt und übergebe es dem Roboter
        Produkt standardtuer = new Standardtuer();
        roboter.produziereProdukt(standardtuer);

        // Warten, bis die Holzbearbeitung abgeschlossen ist
        try {
            Thread.sleep(15 * 1000); // Simulierte Bearbeitungszeit (etwas länger als 10 Sekunden)
        } catch (InterruptedException e) {
            fail("Der Test wurde unerwartet unterbrochen.");
        }

        assertEquals(3, standardtuer.aktuelleZustand(), "Der Zustand der Standardtür sollte nach der Holzbearbeitung auf 3 gesetzt sein.");
    }
}