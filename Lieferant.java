
/**
 * Modelliert einen Lieferdienst, der Materialaufträge der Fabrik entgegennimmt
 * und nach einer simulierten Verzögerung von zwei Tagen zustellt.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class Lieferant extends Thread {

    private int holzEinheiten;
    private int schrauben;
    private int farbEinheiten;
    private int kartonEinheiten;
    private int glasEinheiten;
    private boolean bestellt; // Flag zur Steuerung des Lieferprozesses
    private final long lieferVerzoegerungMillis;
    private volatile boolean running = true;

    /**
     * Standardkonstruktor für den Lieferanten.
     */
    public Lieferant() {
        this(48_000); // 48 Sekunden bei Faktor 1 Stunde = 1 Sekunde
    }

    /**
     * Erweiterter Konstruktor, um die Lieferverzögerung (z.B. für Tests) anzupassen.
     *
     * @param lieferVerzoegerungMillis Dauer in Millisekunden bis zur Auslieferung
     */
    public Lieferant(long lieferVerzoegerungMillis) {
        this.bestellt = false;
        this.lieferVerzoegerungMillis = lieferVerzoegerungMillis;
    }

    /**
     * Nimmt eine Bestellung entgegen und löst den Versandprozess beim Lieferanten aus.
     *
     * @param holzEinheiten   Anzahl bestellter Holzeinheiten
     * @param schrauben       Anzahl bestellter Schrauben
     * @param farbEinheiten   Anzahl bestellter Farbeinheiten
     * @param kartonEinheiten Anzahl bestellter Kartoneinheiten
     * @param glasEinheiten   Anzahl bestellter Glaseinheiten
     */
    public synchronized boolean wareBestellen(int holzEinheiten, int schrauben,
                                              int farbEinheiten, int kartonEinheiten, int glasEinheiten) {
        if (bestellt) {
            System.out.println("Es ist bereits eine Bestellung in Bearbeitung!");
            return false; // Bestellung nicht möglich
        }

        // Bestellung speichern
        this.holzEinheiten = holzEinheiten;
        this.schrauben = schrauben;
        this.farbEinheiten = farbEinheiten;
        this.kartonEinheiten = kartonEinheiten;
        this.glasEinheiten = glasEinheiten;

        bestellt = true; // Bestellung setzen

        // Thread einmalig starten, falls er noch nicht läuft
        if (!isAlive()) {
            start();
        } else {
            notifyAll();
        }

        return true; // Bestellung erfolgreich
    }
    
    /**
     * Führt den Lieferprozess im separaten Thread aus.
     */
    @Override
    public void run() {
        while (running && !isInterrupted()) {
            try {
                synchronized (this) {
                    while (!bestellt && running) {
                        wait();
                    }
                    if (!running) {
                        break;
                    }
                }

                System.out.println("Bestellung aufgegeben. Lieferung in Bearbeitung...");
                Thread.sleep(lieferVerzoegerungMillis);

                synchronized (this) {
                    System.out.println("Die Lieferung ist angekommen:");
                    System.out.println("Holzeinheiten: " + holzEinheiten);
                    System.out.println("Schrauben: " + schrauben);
                    System.out.println("Farbeinheiten: " + farbEinheiten);
                    System.out.println("Kartoneinheiten: " + kartonEinheiten);
                    System.out.println("Glaseinheiten: " + glasEinheiten);

                    // Bestellung abschließen
                    bestellt = false;
                    notifyAll();
                }
            } catch (InterruptedException e) {
                System.out.println("Lieferprozess unterbrochen: " + e.getMessage());
                running = false;
                Thread.currentThread().interrupt();
            }
        }
    }
    
    /**
     * Prüft, ob aktuell eine Zustellung abgewickelt wird.
     *
     * @return true, wenn eine Lieferung noch läuft
    */
    public synchronized boolean istLieferungInBearbeitung() {
        return bestellt;
    }

    /**
     * Blockiert den Aufrufer, bis die laufende Lieferung beendet wurde.
     */
    public synchronized void warteAufLieferungAbschluss() throws InterruptedException {
        while (bestellt) {
            wait();
        }
    }

    /**
     * Beendet den Lieferanten-Thread.
     */
    public synchronized void stopLieferant() {
        running = false;
        notifyAll();
    }

}
