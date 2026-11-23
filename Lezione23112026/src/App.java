import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        String[] nomi = new String[5];
        nomi[0] = "Mario";
        nomi[1] = "Anna";
        System.out.println(nomi[0]);
        System.out.println(nomi.length);
        // Non posso aggiungere elementi in coda ad un array
        
        ArrayList<String> cognomi = new ArrayList<>();
        cognomi.addLast("Rossi");
        cognomi.addLast("Verdi");
        System.out.println(cognomi.get(0));
        System.out.println(cognomi.size());
        cognomi.add(1,"Gialli");
        cognomi.add("Bianchi"); /// Se non specifico la posizione aggiunge in coda
        cognomi.addFirst("Neri");  // Aggiunge in testa
        cognomi.addLast("MrBrown"); // Aggiunge in coda

        for (int i = 0; i < cognomi.size(); i++) {
            System.out.println(cognomi.get(i));
        }
        
        // Si possono aggiungere elementi di tipi diversi nell'ArrayList (ogni elemento deriva da Object)
        ArrayList arrayli = new ArrayList();
        arrayli.addLast("Ciao");
        arrayli.addLast(10); // ATTENZIONE Qui la magia si compie perchè gli interi sono messi nella BOX
        // sarebbe la stessa cosa che scrivere arrayli.addLast(new Integer(10));

    }
}
