
import java.util.LinkedList;

/**
 * Basisklasse für alle Produkte wie Standardtüren und Premiumtüren.
 * Sie hält gemeinsame Eigenschaften wie den Produktzustand bereit und stellt
 * Hilfsmethoden zum Ändern oder Abfragen dieses Zustands zur Verfügung. Die
 * Produktionsschritte werden über eine Liste von Stationen verwaltet.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */


public class Produkt {
    /**
     * Der aktuelle Status des Produkts.
     * 1 = "bestellt", 2 = "in Produktion", 3 = "fertiggestellt".
     */
    protected int zustand = 1; // Standardzustand: 1 ("bestellt")
    
    /**
     * Liste der Roboter, die das Produkt nacheinander bearbeiten.
     */
    private LinkedList<Roboter> produktionsAblauf = new LinkedList<>();

    /**
     * Gibt den aktuellen Zustand des Produkts zurück.
     *
     * @return zustand aktueller Status des Produkts
     */
    
    public int aktuelleZustand() {
        return zustand;
    }

    /**
     * Zustand des Produkts wird geändert
     *
     * @param neuerZustand: neuer Zustand des Produkt
     */
    public void zustandAendern(int neuerZustand) {
        if (neuerZustand < 1 || neuerZustand > 3) {
            throw new IllegalArgumentException("Ungültiger Zustand: " + neuerZustand);
        }
        zustand = neuerZustand;
    }
    
    /**
     * Die Methode naechsteProduktionsStation extrahiert die Roboter aus der produktionsAblauf-Liste 
     * und fügt das aktuelle Produkt zur Produktionsliste des Roboters hinzu.
     */
    public void naechsteProduktionsStation() {
        if (!produktionsAblauf.isEmpty()) {
            // Hole die nächste Station aus dem Produktionsablauf
            Roboter naechsterRoboter = produktionsAblauf.poll();
            System.out.println("Produkt wird an die nächste Station übergeben: " + naechsterRoboter.gibNamen());
    
            // Übergibt das Produkt an den nächsten Roboter
            naechsterRoboter.fuegeProduktHinzu(this);
    
            // Setze den Zustand auf "in Produktion" (2)
            zustandAendern(2);
        } else {
            // Produktionsprozess abgeschlossen: Setze Zustand auf "fertiggestellt" (3)
            zustandAendern(3); // <-- Diese Zeile stellt sicher, dass der Zustand geändert wird.
            System.out.println("Produktionsprozess für das Produkt abgeschlossen.");
        }
    }
    
    /**
     * Die Methode setzeProduktionsAblauf bestimmt die Reihenfolge der Roboter in der Produktion
     * 
     * @param ablauf Der konkrete Ablauf an Robotern, die die Bestellungen in der Produktion durchlaufen
     */
    public void setzeProduktionsAblauf(LinkedList<Roboter> ablauf) {
        produktionsAblauf = ablauf;
    }
}