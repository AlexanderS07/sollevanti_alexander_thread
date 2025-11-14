/**
 * Thread per la fase di taglio della rete da calcio.
 */
public class TaglioRetiThread extends Thread {

    @Override
    public void run() {
        try {
            System.out.println("[TAGLIO] Inizio il taglio della rete...");
            Thread.sleep(600);

            System.out.println("[TAGLIO] Sto completando il taglio...");
            Thread.sleep(400);

            System.out.println("[TAGLIO] Taglio completato.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}