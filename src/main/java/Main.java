public class Main {

    private static final int MIN_ARGS = 3;
    private static final int MAX_ARGS = 4;

    public static void main(String[] args) {
        try {
            // tiene que haber 3 o 4 argumentos
            boolean valido = args.length == MIN_ARGS || args.length == MAX_ARGS;
            int ejercicios = 0;
            int estiramientos = 0;
            int rutinas = 0;

            // paso los tres primeros a numero
            if (valido) {
                ejercicios = leerArgumento(args[0]);
                estiramientos = leerArgumento(args[1]);
                rutinas = leerArgumento(args[2]);
                valido = ejercicios >= 0 && estiramientos >= 0 && rutinas >= 0;
            }

            if (!valido) {
                System.out.println("Uso: java Main <maxEjerciciosPorRutina> <maxEstiramientosPorRutina> <maxRutinasEnCatalogo> [archivoRutinas]");
            } else if (args.length == MAX_ARGS) {
                // el cuarto argumento es el fichero
                new InterfazUsuario(ejercicios, estiramientos, rutinas, args[3]).iniciar();
            } else {
                new InterfazUsuario(ejercicios, estiramientos, rutinas).iniciar();
            }
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    // devuelve -1 si el texto no es un numero
    private static int leerArgumento(String texto) {
        int numero;
        try {
            numero = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            numero = -1;
        }
        return numero;
    }
}