/**
 * Beschreibt eine Premiumtür und die benötigten Materialien für die Fertigung.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class Premiumtuer extends Produkt {
    
    /**
    * Konstante Variablen
    * Die Werte geben die benötigten Komponenten für eine Premiumtür an.
    */
    private static final int HOLZEINHEITEN = 4;
    private static final int SCHRAUBEN = 5;
    private static final int GLASEINHEITEN = 5;
    private static final int FARBEINHEITEN = 1;
    private static final int KARTONEINHEITEN = 5;
    private static final int PRODUKTIONSZEIT = 30; // in Minuten
    
    // Getter-Methoden

    /**
     * Gibt die Anzahl der Holzeinheiten zurück, die für eine Premiumtür benötigt werden.
     * 
     * @return Anzahl der Holzeinheiten
     */
    public static int getHolzeinheiten() {
        return HOLZEINHEITEN;
    }

    /**
     * Gibt die Anzahl der Schrauben zurück, die für eine Premiumtür benötigt werden.
     * 
     * @return Anzahl der Schrauben
     */
    public static int getSchrauben() {
        return SCHRAUBEN;
    }

    /**
     * Gibt die Anzahl der Glaseinheiten zurück, die für eine Premiumtür benötigt werden.
     * 
     * @return Anzahl der Glaseinheiten
     */
    public static int getGlaseinheiten() {
        return GLASEINHEITEN;
    }

    /**
     * Gibt die Anzahl der Farbeinheiten zurück, die für eine Premiumtür benötigt werden.
     * 
     * @return Anzahl der Farbeinheiten
     */
    public static int getFarbeinheiten() {
        return FARBEINHEITEN;
    }

    /**
     * Gibt die Anzahl der Kartoneinheiten zurück, die für die Verpackung einer Premiumtür benötigt werden.
     * 
     * @return Anzahl der Kartoneinheiten
     */ 
    public static int getKartoneinheiten() {
        return KARTONEINHEITEN;
    }

    /**
     * Gibt die Produktionszeit in Minuten zurück, die für eine Premiumtür benötigt wird.
     * 
     * @return Produktionszeit in Minuten
     */
      public static int getProduktionsZeit() {
        return PRODUKTIONSZEIT;
    }
    
}