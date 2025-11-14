# sollevanti_alexander_thread
## 1 Descrizione progetto
### Questo progetto simula il processo industriale di produzione delle reti per calcio utilizzando i thread di Java. Due fasi vengono eseguite in parallelo: taglio e annodatura.

## 2 Struttura
### ProduzioneRetiCalcio – processo principale (gestisce e sincronizza i thread)
TaglioRetiThread – thread che simula la fase di taglio
AnnodaturaRetiThread – thread che simula la fase di annodatura

## 3 Funzionamento
### Ogni thread stampa lo stato del proprio lavoro e utilizza Thread.sleep() per simulare i tempi reali di produzione.
Il thread padre usa join() per attendere la fine dei thread figli.

## 4 Programmi usati
### - Code academy
- Visual Paradigm
- IntelliJ

## 5 Componenti
### Il progetto include:
- Javadoc (cartella compressa)
- UML (PDF)
- Codice Java commentato

## 6 Obbiettivi
### 
- Creazione di thread
- Esecuzione parallela
- Sincronizzazione con join()
- Uso di sleep()
