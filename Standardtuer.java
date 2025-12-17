/**
 * Beschreibt eine Standardtür und die dafür benötigten Ressourcen.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class Standardtuer extends Produkt {
    
    /**
    * Konstante Variablen
    * Die Werte definieren die Stückliste für eine Standardtür.
    */
    private static final int HOLZEINHEITEN = 2;
    private static final int SCHRAUBEN = 10;
    private static final int FARBEINHEITEN = 2;
    private static final int KARTONEINHEITEN = 1;
    private static final int PRODUKTIONSZEIT = 10; //in Minuten

    // Getter-Methoden

    /**
     * Gibt die Anzahl der Holzeinheiten zurück, die für eine Standardtür benötigt werden.
     * 
     * @return Anzahl der Holzeinheiten
     */
    public static int getHolzeinheiten() {
        return HOLZEINHEITEN;
    }

    /**
     * Gibt die Anzahl der Schrauben zurück, die für eine Standardtür benötigt werden.
     * 
     * @return Anzahl der Schrauben
     */
    public static int getSchrauben() {
        return SCHRAUBEN;
    }
    
    /**
     * Gibt die Anzahl der Farbeinheiten zurück, die für eine Standardtür benötigt werden.
     * 
     * @return Anzahl der Farbeinheiten
     */
    public static int getFarbeinheiten() {
        return FARBEINHEITEN;
    }

    /**
     * Gibt die Anzahl der Kartoneinheiten zurück, die für die Verpackung einer Standardtür benötigt werden.
     * 
     * @return Anzahl der Kartoneinheiten
     */
    public static int getKartoneinheiten() {
        return KARTONEINHEITEN;
    }

    /**
     * Gibt die Produktionszeit in Minuten zurück, die für eine Standardtür benötigt wird.
     * 
     * @return Produktionszeit in Minuten
     */
    public static int getProduktionsZeit() {
        return PRODUKTIONSZEIT;
    }
    
}
