package gestione_exception;

public class NombreNegatifException extends Exception {

    private int valeurErronee;


    public NombreNegatifException(String message) {
        super(message);
    }

    public NombreNegatifException(int valeurErronee) {
        super("Valeur négative interdite : " + valeurErronee);
        this.valeurErronee = valeurErronee;
    }

    public int getValeurErronee() {
        return valeurErronee;
    }

}
