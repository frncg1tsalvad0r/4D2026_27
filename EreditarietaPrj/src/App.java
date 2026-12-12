public class App {
    public static void main(String[] args)  {
        Animale[] animali = new Animale[10];
        animali[0] = new Cane();
        animali[1] = new Gatto();
        animali[2] = new Pesce();

        Gatto g = new Gatto();
        g.graffia();
        
        Gatto[] gatti = new Gatto[10];
        gatti[0] = new Gatto();

        // gatti[1] = new Cane(); NON SI PUO' FARE

        Mammifero[] mammiferi = new Mammifero[10];
        mammiferi[0] = new Gatto();
        mammiferi[1] = new Cane();

        //mammiferi[3] = new Pesce(); NON SI PUO' FARE
        System.out.println("FACCIAMOLI CAMMINARE");
        // IMPORTANTISSIMA
        for(int i = 0; i < 3; i++) {
            animali[i].muovi();
        }
        System.out.println("FACCIAMOLI PARLARE");
        // IMPORTANTISSIMA
        for(int i = 0; i < 3; i++) {
            animali[i].comunica();
        }


    }
        
}
