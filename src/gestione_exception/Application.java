package gestione_exception;

public class Application {

    public static void main(String[] args) {

        try {
            EntierNaturel ent = new EntierNaturel(-128);
            System.out.println("le val et positive ");
        } catch (NombreNegatifException e) {
            System.out.println("Erreur : " + e.getMessage());
        }


    }
}
