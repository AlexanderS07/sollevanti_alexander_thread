/**
 * Thread per la fase di annodatura della rete da calcio.
 */
public class AnnodaturaRetiThread extends Thread {

    @Override
    public void run() {
        try {
            System.out.println("[ANNODATURA] Inizio annodatura della rete...");
            Thread.sleep(700);

            System.out.println("[ANNODATURA] Rinforzo nodi e intreccio...");
            Thread.sleep(500);

            System.out.println("[ANNODATURA] Annodatura completata.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}