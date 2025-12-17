
import java.util.LinkedList;

/**
 * Abstrakte Basis für die spezialisierten Roboter innerhalb der Fertigung.
 * Baut auf der Klasse Thread auf und arbeitet Produkte aus einer Warteschlange ab.
 *
 * Funktionen der Klasse:
 * - Verwaltung einer Warteschlange für anstehende Produkte.
 * - Verarbeitung der Produkte über `produziereProdukt` (von Unterklassen zu implementieren).
 * - Endlosschleife zur fortlaufenden Abarbeitung neuer Aufträge.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public abstract class Roboter extends Thread {
    
    private LinkedList<Produkt> warteschlange = new LinkedList<>(); // Warteschlange für Produkte
    private String name; // Roboter-Name
    private int produktionsZeit; // Produktionszeit pro Roboter

    /**
     * Konstruktor der Klasse Roboter.
     */
    public Roboter(String name, int produktionsZeit) {
        this.name = name;
        this.produktionsZeit = produktionsZeit;
    }

    /**
     * Fügt der Warteschlange ein Produkt hinzu.
     *
     * @param produkt Produkt, das in die Warteschlange aufgenommen wird
     */
    public synchronized void fuegeProduktHinzu(Produkt produkt) {
        warteschlange.add(produkt);
        notify(); // Benachrichtige den Thread, dass ein neues Produkt eingetroffen ist
    }

    /**
     * Die Hauptlogik des Roboters, die in einem separaten Thread ausgeführt wird.
     * Der Roboter überprüft kontinuierlich die Warteschlange und verarbeitet Produkte,sobald sie verfügbar sind.
     */
    
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Produkt produkt;
                synchronized (this) { // Synchronisierung notwendig
                    while (warteschlange.isEmpty()) {
                        System.out.println(name + ": Keine Produkte in der Warteschlange. Warte...");
                        wait(); // Jetzt korrekt synchronisiert
                    }
                    produkt = warteschlange.poll(); // Produkt aus der Warteschlange holen
                }
                // Produkt außerhalb des synchronisierten Blocks bearbeiten
                if (produkt != null) {
                    produziereProdukt(produkt);
                }
            } catch (InterruptedException e) {
                System.err.println(name + ": Roboter wurde unterbrochen.");
                Thread.currentThread().interrupt(); // Interrupt-Flag zurücksetzen
                break; // Schleife sauber beenden
            }
        }
        System.out.println(name + ": Roboter gestoppt.");
    }
    
    /**
     * Setter für die Produktionszeit
     * 
     * @param zeit Die neu gesetzte Produktionszeit
     */
    public void setzeProduktionsZeit(int zeit) {
        this.produktionsZeit = zeit;
    }

    /**
     * Getter für den Namen des Roboters
     * 
     * @retun Den Namen des Roboters
     */
    public String gibNamen() {
        return name;
    }
    
    /**
     * Abstrakte Methode zur spezifischen Verarbeitung eines Produkts. Wird im jeweiligen Roboter overriden.
     * 
     * @param produkt Produkt, was durch den Roboter produziert werden soll.
     */
    public abstract void produziereProdukt(Produkt produkt);
    
    /**
     * Diese Methode stoppt den Roboter
     */
    public void stopRoboter() {
        interrupt(); // Beendet den Thread
    }

}
