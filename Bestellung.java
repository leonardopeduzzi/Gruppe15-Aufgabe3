
import java.util.ArrayList;

/**
 * Verwaltet die Daten einer einzelnen Bestellung und fasst alle zugehörigen Produkte zusammen.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class Bestellung {
    // Variablen
    private ArrayList<Produkt> bestellteProdukte = new ArrayList<>();
    private boolean bestellBestaetigung = false; 
    private int beschaffungsZeit;
    private int anzahlStandardTueren;
    private int anzahlPremiumTueren;
    private int bestellungsNr;
    private float lieferzeit; // Neues Attribut für die Lieferzeit
    private boolean alleProdukteProduziert = false;

   /**
    * Erstellt eine neue Bestellung und fügt die gewünschten Standard- und Premiumtüren hinzu.
    *
    * @param anzahlStandardTueren Anzahl der bestellten Standardtüren (muss nicht negativ sein)
    * @param anzahlPremiumTueren  Anzahl der bestellten Premiumtüren (muss nicht negativ sein)
    * @param bestellungsNr        Eindeutige Kennung der Bestellung
    * @throws IllegalArgumentException wenn ungültige Eingaben erfolgen
    */
    public Bestellung(int anzahlStandardTueren, int anzahlPremiumTueren, int bestellungsNr) {
        // Validierung der Eingabewerte, um sicherzustellen, dass keine negativen Werte erlaubt sind
        if (anzahlStandardTueren < 0 || anzahlPremiumTueren < 0) {
            throw new IllegalArgumentException("Die Anzahl der Türen darf nicht negativ sein.");
        }

        // Validierung: Bestellung darf nicht 0 Standardtüren und 0 Premiumtüren haben
        if (anzahlStandardTueren == 0 && anzahlPremiumTueren == 0) {
            throw new IllegalArgumentException("Eine Bestellung mit 0 Standardtüren und 0 Premiumtüren ist nicht zulässig.");
        }
        
        // Validierung: Die Bestellungsnummer darf nicht <= 0 sein
        if (bestellungsNr <= 0) {
        throw new IllegalArgumentException("Die Bestellnummer muss positiv sein.");
        }
        
        // Validierung: Es dürfen keine unrealistisch großen Bestellungen aufgegeben werden können
        if (anzahlStandardTueren >= 1000 || anzahlPremiumTueren >= 1000) {
            throw new IllegalArgumentException("Eine Bestellung mit über 1000 Standardtüren und / oder 1000 Premiumtüren ist nicht zulässig.");
        }
        
        // Validierung: Es dürfen keine Dezimalzahlen für die Anzahl der Türen verwendet werden 
        // Dies ist beim integer Datentyp sowieso nicht möglich, dennoch haben wir das throw-Argument integriert, 
        // falls der Datentyp z.B. auf double geändert werden würde.
        if (anzahlStandardTueren % 1 != 0 || anzahlPremiumTueren % 1 != 0) {
            throw new IllegalArgumentException("Die Anzahl der Standardtüren und Premiumtüren darf keine Dezimalzahlen enthalten.");
        }

        // Initialisiere die Variabeln
        this.anzahlStandardTueren = anzahlStandardTueren;
        this.anzahlPremiumTueren = anzahlPremiumTueren;
        this.bestellungsNr = bestellungsNr;
        
        // Standardtüren zur Bestellung hinzufügen
        for (int i = 0; i < anzahlStandardTueren; i++) {
            Produkt standardtuer = new Standardtuer();
            bestellteProdukte.add(standardtuer);
        }
        
        // Premiumtüren zur Bestellung hinzufügen
        for (int i = 0; i < anzahlPremiumTueren; i++) {
            Produkt premiumtuer = new Premiumtuer();
            bestellteProdukte.add(premiumtuer);
        }
    }

    // Getter-Methoden
    
    /**
     * Gibt zurück, ob die Bestellung bestätigt wurde.
     * 
     * @return true, wenn die Bestellung bestätigt wurde, ansonsten false
     */
    public boolean gibBestellBestaetigung() {
        return bestellBestaetigung;
    }
    
    /**
     * Gibt die Beschaffungszeit in Tagen zurück.
     * 
     * @return Die Beschaffungszeit in Tagen
     */
    public int gibBeschaffungsZeit() {
        return beschaffungsZeit;
    }
    
    /**
     * Gibt die Bestellnummer der Bestellung zurück.
     * 
     * @return Die Bestellnummer
     */
    public int gibBestellungsNr() {
        return bestellungsNr;
    }
    
    /**
     * Gibt die Anzahl der bestellten Standardtüren zurück.
     * 
     * @return Die Anzahl der Standardtüren
     */
    public int gibAnzahlStandardTueren() {
        return anzahlStandardTueren;
    }

    /**
     * Gibt die Anzahl der bestellten Premiumtüren zurück.
     * 
     * @return Die Anzahl der Premiumtüren
     */    
    public int gibAnzahlPremiumTueren() {
        return anzahlPremiumTueren;
    }
    
    /**
     * Gibt die Lieferzeit in Tagen zurück.
     * 
     * @return Die Lieferzeit in Tagen
     */
    public float gibLieferzeit() {
        return lieferzeit;
    }    
    
    /**
     * Gibt die Liste der bestellten Produkte zurück.
     * 
     * @return Die Liste der bestellten Produkte
     */
    public ArrayList<Produkt> liefereBestellteProdukte() {
        return bestellteProdukte;
    }
    
    /**
     * Gibt zurück, ob die Bestellung abgeschlossen wurde.
     * 
     * @return true, wenn die Bestellung abgeschlossen ist, sonst false
     */
    public boolean gibAlleProdukteProduziert() {
        return alleProdukteProduziert;
    }

    // Setter-Methoden
    /**
     * Bestätigt die Bestellung, indem das Attribut bestellBestaetigung auf true gesetzt wird.
     *
     */
    public void bestellungBestaetigen() {  
        this.bestellBestaetigung = true;         
    }
    
    /**
     * Setzt die Beschaffungszeit für die Bestellung.
     * 
     * @param zeit Die neue Beschaffungszeit in Tagen
     */
    public void setzeBeschaffungsZeit(int zeit) {  
        this.beschaffungsZeit = zeit;
    }
    
    /**
     * Setzt die Lieferzeit für die Bestellung.
     * 
     * @param lieferzeit Die neue Lieferzeit in Tagen
     */
    public void setzeLieferzeit(float lieferzeit) {
        this.lieferzeit = lieferzeit;
    }

    /**
     * Setzt den Status der Bestellung auf abgeschlossen.
     * 
     */
    public void setzeAlleProdukteProduziert() {
        this.alleProdukteProduziert = true;
    }

}