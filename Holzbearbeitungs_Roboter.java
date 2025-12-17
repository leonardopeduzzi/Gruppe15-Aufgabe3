
/**
 * Spezialisierte Roboterklasse für die Holzbearbeitung, basierend auf der Basisklasse Roboter.
 * Sie übernimmt die Bearbeitung von Standard- und Premiumtüren und setzt deren Fortschritt.
 *
 * Produktionszeiten:
 * - Standardtür: 10 Minuten (simuliert als 0.16 Sekunden)
 * - Premiumtür: 30 Minuten (simuliert als 0.5 Sekunden)
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class Holzbearbeitungs_Roboter extends Roboter {

    /**
     * Konstruktor der Klasse Holzbearbeitungs_Roboter, ruft den Superklassen-Konstruktor auf.
     */
    public Holzbearbeitungs_Roboter() {
        super("Holzbearbeitungs_Roboter", 0); // Produktionszeit wird pro Produkt definiert
    }
  
    /**
     * Simuliert die Holzbearbeitung für ein Produkt.
     * Der Thread schläft 10 Minuten (167 Millisekunden) bei Standardtüren
     * oder 30 Minuten (500 Millisekunden) bei Premiumtüren, um die Bearbeitungszeit nachzustellen.
     * Nach Abschluss wird das Produkt für den nächsten Schritt markiert.
     *
     * @param produkt Produkt, das produziert wird
     *
     */
    
    @Override
    public void produziereProdukt(Produkt produkt) {
        try {
            if (produkt instanceof Standardtuer) {
                System.out.println("Holzbearbeitungs_Roboter: Bearbeitung einer Standardtür gestartet.");
                Thread.sleep(167); // 10 Minuten simuliert,wenn eine Stunde gleich einer Sekunde ist
            } else if (produkt instanceof Premiumtuer) {
                System.out.println("Holzbearbeitungs_Roboter: Bearbeitung einer Premiumtür gestartet.");
                Thread.sleep(500); // 30 Minuten simuliert,wenn eine Stunde gleich einer Sekunde ist
            }

            // Übergibt das Produkt an die nächste Produktionsstation
            produkt.naechsteProduktionsStation();
            System.out.println("Holzbearbeitungs_Roboter: Bearbeitung abgeschlossen. Weiterleitung zur nächsten Station.");

        } catch (InterruptedException e) {
            System.err.println("Holzbearbeitungs_Roboter: Bearbeitung unterbrochen: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.err.println("Holzbearbeitungs_Roboter: Unerwarteter Fehler: " + e.getMessage());
        }
    }
}
