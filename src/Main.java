public class Main {
    public static void main(String[] args) {
        try {
            EntierNaturel entier = new EntierNaturel(8);
            System.out.println("Valeur actuelle : " + entier.getVal());

            entier.decrementer();
            System.out.println("Après décrémentation : " + entier.getVal());

            entier.decrementer();
            System.out.println("Après décrémentation : " + entier.getVal());

            entier.decrementer(); // Provoque une exception

        } catch (NombreNegatifException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Valeur erronée : " + e.getValeurErronée());
        }
    }
}
