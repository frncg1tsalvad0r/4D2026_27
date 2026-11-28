import java.time.LocalDateTime;
import java.util.Scanner;

public class App {

    public static void stampaMenu() {
        System.out.println("**************************************");
        System.out.println("***********   MENU        ************");
        System.out.println("**************************************");
        System.out.println("0) ESCI");
        System.out.println("1) PARCHEGGIA");
        System.out.println("2) VISUALIZZA STATO PARCHEGGIO");
        System.out.println("3) LIBERA POSTO DA POSISIONE");
        System.out.println("4) LIBERA POSTO DA TARGA VEICOLO");
        System.out.print("SCEGLI>");

    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Veicolo[] veicoli = new Veicolo[20];
        while(true) {
            stampaMenu();
            int scelta = sc.nextInt();
            sc.nextLine(); // PULISCI IL BUFFER
            if(scelta == 0){
                System.out.println("Bye Bye.. ");
                break;
            } else if(scelta == 1) {
                // INSERISCI AUTO NEL PARCHEGGIO
                System.out.println("Dammi i dati del veicolo");
                System.out.print("Inserisci la targa del veicolo: ");
                String targa = sc.nextLine();
                System.out.print("Inserisci nome proprietario: ");
                String proprietario = sc.nextLine();
                System.out.print("Inserisci la posizione nel parcheggio: ");
                int posizione = sc.nextInt();
                sc.nextLine();   // PULISCI IL BUFFER
                Veicolo v = new Veicolo(targa, proprietario, LocalDateTime.now());
                if(veicoli[posizione] == null) {
                    // Parcheggio il veicolo
                    veicoli[posizione] = v;
                    System.out.println("Vericolo parcheggiato correttamente");
                }
                else {
                    // Posizione parcheggio occupata
                    System.out.println("Posizione occupata, prova una altra posizione");
                }

            } else if(scelta == 2) {
                // VISUALIZZA STATO PARCHEGGIO
                for(int i = 0; i < veicoli.length; i++) {
                    if(veicoli[i] == null) {
                        System.out.println(i + "=" + "LIBERO");
                    } else {
                        System.out.println(i + "=" + veicoli[i].toString());
                    }
                }
            } else if(scelta == 3) {
                // LIBERA POSTO VEICOLO
                System.out.print("Inserisci la posizione del veicolo: ");
                int posizione = sc.nextInt();
                sc.nextLine(); // Svuota buffer
                if(veicoli[posizione] != null) {
                    // Da completare con la stampa del tempo di occupazione
                    veicoli[posizione] = null;
                } else {
                    System.out.print("Nessun veicolo parcheggiato");
                }
            }
        }

        sc.close();
    }
}
