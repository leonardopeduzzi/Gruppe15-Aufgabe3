
import java.util.ArrayList;

/**
 * Einstiegspunkt für die Simulation: nimmt Bestellungen entgegen, verwaltet sie und koordiniert Lager und Nachbestellungen.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */
public class Fabrik {
    
    // Liste zur Speicherung der Bestellungen
    private ArrayList<Bestellung> bestellungen = new ArrayList<>();

    // Zähler für die Bestellnummern
    private int bestellungsNr = 1;
    
    // Die Zeit die es braucht (in Minuten), um den Typ Tür, der hergestellt wird zu ändern.  
    float umkonfigurierungsZeit;
    
    // Initialisierung der Lieferanten und Lager Klassen
    Lieferant lieferant;
    Lager lager;
    
    // Zähler für die Anzahl Lager-Auffüllungen
    private int lagerAuffuellungen = 0; 
    
    /**
     * Konstruktor der Klasse, initialisiert die zentralen Verwaltungsobjekte.
     */
    public Fabrik() {
        bestellungen = new ArrayList<Bestellung>();
        bestellungsNr = 0; // optional
        lager = new Lager();
        lieferant = new Lieferant();

        lagerAuffuellungen = 0;
    }
    
    /**
    * Main-Methode als Einstiegspunkt des Programms
    * Erstellt eine Instanz der Fabrik.
    *
    * @param args Argumente der Kommandozeile
    */
    public static void main(String[] args) {
        Fabrik fabrik = new Fabrik();
    }

    /**
     * Methode, um eine neue Bestellung aufzugeben.
     * Fügt eine Bestellung mit der angegebenen Anzahl von Standard- und Premiumtüren hinzu.
     *
     * @param anzahlStandardTueren Die Anzahl der bestellten Standardtüren
     * @param anzahlPremiumTueren Die Anzahl der bestellten Premiumtüren
     */
    public void bestellungAufgeben(int anzahlStandardTueren, int anzahlPremiumTueren) {

        // Prüfe, ob die Bestellung gültig ist
        if (anzahlStandardTueren < 0 || anzahlPremiumTueren < 0) {
            System.out.println("\nUngültige Bestellmenge. Kann nicht negativ sein.");
        } else if (anzahlStandardTueren == 0 && anzahlPremiumTueren == 0) {
            System.out.println("\nDie Bestellung muss mindestens ein Produkt enthalten.");
        } else if (anzahlStandardTueren >= 1000 || anzahlPremiumTueren >= 1000) {
            System.out.println("\nBestellmenge ist zu gross. Maximal Tausend pro Artikel.");
        } else {
            
            // Erhöhe die Bestellnummer, da die Bestellung gültig ist
            bestellungsNr++;
            
            // Erstelle die Bestellung mit der aktuellen Bestellnummer
            Bestellung bestellung = new Bestellung(anzahlStandardTueren, anzahlPremiumTueren, bestellungsNr);
            
            // Bestellung bestätigen
            bestellung.bestellungBestaetigen();
            
            // Fügt die Bestellung zur Liste der Bestellungen hinzu
            bestellungen.add(bestellung);
            
            // Berechnung und Setzen der Beschaffungszeit
            int beschaffungsZeit = lager.gibBeschaffungsZeit(bestellungen);
            bestellung.setzeBeschaffungsZeit(beschaffungsZeit);
                
            // Muss umkonfiguriert werden, also werden sowohl Standard- als auch Premiumtüren nachgefragt? 
            // Wenn nicht dann keine Umkonfigurierung.
            if (anzahlStandardTueren == 0 || anzahlPremiumTueren == 0){
                umkonfigurierungsZeit = 0.0f;
            } else {
                umkonfigurierungsZeit = 60; // Die Zeit die es braucht (in Minuten), um den Typ Tür, der hergestellt wird zu ändern.  
            }
            
            // Berechnung und Setzen der Lieferzeit: 
            // Produktionszeit (in Minuten) + Beschaffungszeit + Standardlieferzeit (1 Tag) + UmkonfigurierungsZeit
            float lieferZeit = (anzahlStandardTueren * Standardtuer.getProduktionsZeit() 
                    + anzahlPremiumTueren * Premiumtuer.getProduktionsZeit() + umkonfigurierungsZeit) 
                    / (60.0f * 24.0f) + bestellung.gibBeschaffungsZeit() + 1.0f;
            bestellung.setzeLieferzeit(lieferZeit);
            
            // Gibt die Bestelldetails aus
            System.out.println("Bestellung Nr. " + bestellung.gibBestellungsNr() + " erfolgreich aufgegeben:");
            System.out.println("Anzahl bestellter Standardtüren: " + bestellung.gibAnzahlStandardTueren());
            System.out.println("Anzahl bestellter Premiumtüren: " + bestellung.gibAnzahlPremiumTueren());
            System.out.println("Beschaffungszeit: " + bestellung.gibBeschaffungsZeit() + " Tage");
            System.out.println("Lieferzeit: " + String.format("%.2f", lieferZeit) + " Tage\n");
            
            // Der Lagerbestand wird aufgefüllt, wenn nicht genug Materialien vorhanden sind (beschaffungsZeit > 0)
            if (beschaffungsZeit > 0) {
                this.lagerAuffuellen();
            }
            
        }
    }

    /**
     * Methode, um alle Bestellungen auszugeben. 
     * Gibt eine Liste aller Bestellungen mit ihren Details aus.
     */
    public void bestellungenAusgeben() {
        if (bestellungen.isEmpty()) {
            System.out.println("Es gibt keine Bestellungen.");
        } else {
            for (Bestellung bestellung : bestellungen) {
                System.out.println("-------- Bestellnr: " + bestellung.gibBestellungsNr() + " -------- ");
                System.out.println("Bestellbestätigung: " + bestellung.gibBestellBestaetigung());
                System.out.println("Anzahl bestellter Standardtüren: " + bestellung.gibAnzahlStandardTueren());
                System.out.println("Anzahl bestellter Premiumtüren: " + bestellung.gibAnzahlPremiumTueren());
                System.out.println("Beschaffungszeit: " + Math.round(bestellung.gibBeschaffungsZeit()) + " Tage");
                System.out.println("Lieferzeit: " + Math.round(bestellung.gibLieferzeit()) + " Tage\n");
            }
        }
    }

    /**
     * Methode, um das Lager aufzufüllen.
     * Bestellt die fehlenden Materialien beim Lieferanten und aktualisiert den Lagerbestand nach der Lieferverzögerung.
     */
    public void lagerAuffuellen() {
        lager.lagerAuffuellen(bestellungen);
        lager.lagerBestandAusgeben();
        this.lagerAuffuellungen++;
    }
    
    /**
     * Getter-Methode für die Liste der Bestellungen; dient als Basis für die Test-Klasse
     * 
     * @return getBestellungen wird retourniert
     */
    public ArrayList<Bestellung> getBestellungen() {
        return new ArrayList<>(bestellungen); // Gibt eine Kopie zurück, um direkte Manipulationen zu verhindern
    }
    
    /**
     * Getter-Methode für eine Instanz des Lagers; dient als Basis für die Test-Klasse
     * 
     * @return bestellteProdukte wird retourniert
     */
    public Lager getLager() {
        return this.lager;
    }

    /**
     * Getter-Methode für die Anzahl an Lagerauffüllungen; dient als Basis für die Test-Klasse
     * 
     * @return lagerAuffuellungen wird retourniert
     */
    public int getLagerAuffuellungen() {
        return this.lagerAuffuellungen;
    }
}