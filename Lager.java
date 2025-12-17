import java.util.ArrayList;

/**
 * Verantwortlich für die Verwaltung der Lagerbestände sowie das Nachordern von Materialien.
 *
 * Funktionen:
 * - Prüft, ob angefragte Mengen innerhalb der Lagerkapazität liegen.
 * - Ermittelt den Materialbedarf für eingehende Bestellungen.
 * - Initiiert Auffüllungen über den Lieferanten.
 * - Gibt den aktuellen Bestand aus.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */
public class Lager {
    // Maximale Lagerkapazitäten
    private static final int MAXHOLZEINHEITEN = 1000;
    private static final int MAXSCHRAUBEN= 5000;
    private static final int MAXFARBEINHEITEN = 1000;
    private static final int MAXKARTONEINHEITEN = 1000;
    private static final int MAXGLASEINHEITEN = 100;

    // Aktueller Lagerbestand
    private int vorhandeneHolzeinheiten;
    private int vorhandeneSchrauben;
    private int vorhandeneFarbeinheiten;
    private int vorhandeneKartoneinheiten;
    private int vorhandeneGlaseinheiten;

    // Zugriff auf Lieferantenklasse
    private Lieferant lieferant;
    
    /**
     * Legt ein neues Lager mit Startbeständen an.
     */
    public Lager() {

        this.vorhandeneHolzeinheiten = MAXHOLZEINHEITEN;
        this.vorhandeneSchrauben = MAXSCHRAUBEN;
        this.vorhandeneFarbeinheiten = MAXFARBEINHEITEN;
        this.vorhandeneKartoneinheiten = MAXKARTONEINHEITEN;
        this.vorhandeneGlaseinheiten = MAXGLASEINHEITEN;

        lieferant = new Lieferant();
    }

    /**
     * Berechnet die Beschaffungszeit in Tagen für eine Bestellung.
     * 0 Tage, wenn das Lager voll ist
     * 2 Tage, wenn nachbestellt werden muss
     *
     * @param bestellungen Die Bestellungen, für die die Beschaffungszeit berechnet wird
     * @return Beschaffungszeit in Tagen
     */
   public int gibBeschaffungsZeit(ArrayList<Bestellung> bestellungen) {
        int benoetigteHolzeinheiten = 0;
        int benoetigteSchrauben = 0;
        int benoetigteFarbeinheiten = 0;
        int benoetigteKartoneinheiten = 0;
        int benoetigteGlaseinheiten = 0;
        
        // Temporäre Lagerbestände
        int tempHolzeinheiten = vorhandeneHolzeinheiten;
        int tempSchrauben = vorhandeneSchrauben;
        int tempFarbeinheiten = vorhandeneFarbeinheiten;
        int tempKartoneinheiten = vorhandeneKartoneinheiten;
        int tempGlaseinheiten = vorhandeneGlaseinheiten;

        // Berechnung der benötigten Materialien   
        for (Bestellung bestellung : bestellungen) {
            if(istNachfrageUeberLimit(bestellung)){
                return 2;
                } else {
                    for (Produkt produkt : bestellung.liefereBestellteProdukte()) {
                            if (produkt instanceof Standardtuer) {
                                benoetigteHolzeinheiten += Standardtuer.getHolzeinheiten();
                                benoetigteSchrauben += Standardtuer.getSchrauben();
                                benoetigteFarbeinheiten += Standardtuer.getFarbeinheiten();
                                benoetigteKartoneinheiten += Standardtuer.getKartoneinheiten();
                
                            } else if (produkt instanceof Premiumtuer) {
                                benoetigteHolzeinheiten += Premiumtuer.getHolzeinheiten();
                                benoetigteSchrauben += Premiumtuer.getSchrauben();
                                benoetigteFarbeinheiten += Premiumtuer.getFarbeinheiten();
                                benoetigteKartoneinheiten += Premiumtuer.getKartoneinheiten();
                                benoetigteGlaseinheiten += Premiumtuer.getGlaseinheiten();
                            }
                    }
                }
        }
        
        // Update der vorhandenen Einheiten
        vorhandeneHolzeinheiten = Math.max(MAXHOLZEINHEITEN - benoetigteHolzeinheiten, 0);
        vorhandeneSchrauben = Math.max(MAXSCHRAUBEN - benoetigteSchrauben, 0);
        vorhandeneFarbeinheiten = Math.max(MAXFARBEINHEITEN - benoetigteFarbeinheiten, 0);
        vorhandeneKartoneinheiten = Math.max(MAXKARTONEINHEITEN - benoetigteKartoneinheiten, 0);
        vorhandeneGlaseinheiten = Math.max(MAXGLASEINHEITEN - benoetigteGlaseinheiten, 0);
        
        // Test ob genug Materialien vorhanden sind zur Berechnung der Beschaffungszeit
        if (benoetigteHolzeinheiten <= tempHolzeinheiten &&
            benoetigteSchrauben <= tempSchrauben &&
            benoetigteFarbeinheiten <= tempFarbeinheiten &&
            benoetigteKartoneinheiten <= tempKartoneinheiten &&
            benoetigteGlaseinheiten <= tempGlaseinheiten) {
            return 0; // 0 Tage Beschaffungszeit
        }
        
        return 2; // sonst 2 Tage Beschaffungszeit
        
    }
    
    /**
     * Die Methode lagerAuffuellen füllt das Lager durch Bestellung von Materialien beim Lieferanten auf.
     */

    public void lagerAuffuellen(ArrayList<Bestellung> bestellungen) {

        int benoetigteHolzeinheiten = 0;
        int benoetigteSchrauben = 0;
        int benoetigteFarbeinheiten = 0;
        int benoetigteKartoneinheiten = 0;
        int benoetigteGlaseinheiten = 0;

        // Berechnung der benötigten Materialien   
        for (Bestellung bestellung : bestellungen) {
            for (Produkt produkt : bestellung.liefereBestellteProdukte()) {
                    if (produkt instanceof Standardtuer) {
                        benoetigteHolzeinheiten += Standardtuer.getHolzeinheiten();
                        benoetigteSchrauben += Standardtuer.getSchrauben();
                        benoetigteFarbeinheiten += Standardtuer.getFarbeinheiten();
                        benoetigteKartoneinheiten += Standardtuer.getKartoneinheiten();
        
                    } else if (produkt instanceof Premiumtuer) {
                        benoetigteHolzeinheiten += Premiumtuer.getHolzeinheiten();
                        benoetigteSchrauben += Premiumtuer.getSchrauben();
                        benoetigteFarbeinheiten += Premiumtuer.getFarbeinheiten();
                        benoetigteKartoneinheiten += Premiumtuer.getKartoneinheiten();
                        benoetigteGlaseinheiten += Premiumtuer.getGlaseinheiten();
                    }
            }
        }            
        
        // Update der vorhandenen Einheiten
        vorhandeneHolzeinheiten = Math.max(MAXHOLZEINHEITEN - benoetigteHolzeinheiten, 0);
        vorhandeneSchrauben = Math.max(MAXSCHRAUBEN - benoetigteSchrauben, 0);
        vorhandeneFarbeinheiten = Math.max(MAXFARBEINHEITEN - benoetigteFarbeinheiten, 0);
        vorhandeneKartoneinheiten = Math.max(MAXKARTONEINHEITEN - benoetigteKartoneinheiten, 0);
        vorhandeneGlaseinheiten = Math.max(MAXGLASEINHEITEN - benoetigteGlaseinheiten, 0);
        
        // Berechnung der zu bestellenden Einheiten
        int zuBestellendeHolzeinheiten = MAXHOLZEINHEITEN - vorhandeneHolzeinheiten;
        int zuBestellendeSchrauben = MAXSCHRAUBEN - vorhandeneSchrauben;
        int zuBestellendeFarbeinheiten = MAXFARBEINHEITEN - vorhandeneFarbeinheiten;
        int zuBestellendeKartoneinheiten = MAXKARTONEINHEITEN - vorhandeneKartoneinheiten;
        int zuBestellendeGlaseinheiten = MAXGLASEINHEITEN - vorhandeneGlaseinheiten;
    
        // Prüfung ob alle Materialien bestellt werden können
        if (lieferant.wareBestellen(zuBestellendeHolzeinheiten, zuBestellendeSchrauben, zuBestellendeFarbeinheiten,
                zuBestellendeKartoneinheiten, zuBestellendeGlaseinheiten)) {
            System.out.println("Das Lager muss aufgefüllt werden, wir haben müsenn eine Bestellung beim Lieferanten aufgeben.");

            try {
                lieferant.warteAufLieferungAbschluss();
            } catch (InterruptedException e) {
                System.out.println("Warten auf Lieferung unterbrochen: " + e.getMessage());
                Thread.currentThread().interrupt();
            }

            // Aktualisiere den Lagerbestand nach der Lieferung
            vorhandeneHolzeinheiten = MAXHOLZEINHEITEN;
            vorhandeneSchrauben = MAXSCHRAUBEN;
            vorhandeneFarbeinheiten = MAXFARBEINHEITEN;
            vorhandeneKartoneinheiten = MAXKARTONEINHEITEN;
            vorhandeneGlaseinheiten = MAXGLASEINHEITEN;

            System.out.println("Das Lager wurde erfolgreich aufgefüllt.");
        } else {
            System.out.println("Fehler: Das Lager konnte nicht aufgefüllt werden.");
        }
    }

    /**
     * Gibt den aktuellen Lagerbestand aus.
     */
    public void lagerBestandAusgeben() {    
        System.out.println("Aktueller Lagerbestand:");
        System.out.println("Holzeinheiten: " + vorhandeneHolzeinheiten);
        System.out.println("Schrauben: " + vorhandeneSchrauben);
        System.out.println("Farbeinheiten: " + vorhandeneFarbeinheiten);
        System.out.println("Kartoneinheiten: " + vorhandeneKartoneinheiten);
        System.out.println("Glaseinheiten: " + vorhandeneGlaseinheiten);
    }

    /**
     * Überprüft, ob die Nachfrage das Materiallimit überschreitet.
     * Es soll nie eine Bestellung zugelassen werden, nach der mehr als 1 volles Lager an Materialien benötigt (gemäss Aufgabe 3).
     * 
     * @param bestellung Die zu prüfende Bestellung
     * @return true, wenn die Nachfrage das Limit überschreitet, sonst false
     */
    public boolean istNachfrageUeberLimit(Bestellung bestellung) {

        int benoetigteHolzeinheiten = 0;
        int benoetigteSchrauben = 0;
        int benoetigteFarbeinheiten = 0;
        int benoetigteKartoneinheiten = 0;
        int benoetigteGlaseinheiten = 0;
    
        for (Produkt produkt : bestellung.liefereBestellteProdukte()) {
            if (produkt instanceof Standardtuer) {
                benoetigteHolzeinheiten += Standardtuer.getHolzeinheiten();
                benoetigteSchrauben += Standardtuer.getSchrauben();
                benoetigteFarbeinheiten += Standardtuer.getFarbeinheiten();
                benoetigteKartoneinheiten += Standardtuer.getKartoneinheiten();
            } else if (produkt instanceof Premiumtuer) {
                benoetigteHolzeinheiten += Premiumtuer.getHolzeinheiten();
                benoetigteSchrauben += Premiumtuer.getSchrauben();
                benoetigteFarbeinheiten += Premiumtuer.getFarbeinheiten();
                benoetigteKartoneinheiten += Premiumtuer.getKartoneinheiten();
                benoetigteGlaseinheiten += Premiumtuer.getGlaseinheiten();
            }
        }
    
        // Prüfe, ob die Nachfrage das aktuelle Lager übersteigt
        return (benoetigteHolzeinheiten > vorhandeneHolzeinheiten ||
                benoetigteSchrauben > vorhandeneSchrauben ||
                benoetigteFarbeinheiten > vorhandeneFarbeinheiten ||
                benoetigteKartoneinheiten > vorhandeneKartoneinheiten ||
                benoetigteGlaseinheiten > vorhandeneGlaseinheiten);
    }

    // Getter-Methoden für Tests
    public int gibVorhandeneHolzeinheiten() {
        return vorhandeneHolzeinheiten;
    }

    public int gibVorhandeneSchrauben() {
        return vorhandeneSchrauben;
    }

    public int gibVorhandeneFarbeinheiten() {
        return vorhandeneFarbeinheiten;
    }

    public int gibVorhandeneKartoneinheiten() {
        return vorhandeneKartoneinheiten;
    }

    public int gibVorhandeneGlaseinheiten() {
        return vorhandeneGlaseinheiten;
    }
}
