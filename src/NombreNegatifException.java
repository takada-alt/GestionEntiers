public class NombreNegatifException extends Exception {
    private int valeurErronée;

    public NombreNegatifException(String message, int valeur) {
        super(message);
        this.valeurErronée = valeur;
    }

    public int getValeurErronée() {
        return valeurErronée;
    }
}
