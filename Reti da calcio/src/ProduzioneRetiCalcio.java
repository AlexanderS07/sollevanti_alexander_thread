/**
 * Classe principale che avvia la produzione delle reti da calcio.
 * Avvia i due thread (Taglio e Annodatura) e usa join()
 * per attendere il completamento.
 */
public class ProduzioneRetiCalcio {

    public static void main(String[] args) {

        System.out.println("=== INIZIO PRODUZIONE ===");

        Thread taglio = new TaglioRetiThread();
        Thread annodatura = new AnnodaturaRetiThread();

        taglio.start();
        annodatura.start();

        try {
            taglio.join();
            annodatura.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("=== PRODUZIONE COMPLETATA ===");
    }
}