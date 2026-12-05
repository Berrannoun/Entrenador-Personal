import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
/*
 * El catálogo guarda rutinas en un array de tamaño fijo, en el orden en que se añaden.
 * También sabe guardarlas en un fichero y volver a cargarlas.
 */
public class CatalogoDeRutinas {
    private Rutina[] rutinas;
    private int numRutinas;
// Crea un catálogo vacío en el que caben como mucho maxRutinasEnCatalogo rutinas.
    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        rutinas = new Rutina[maxRutinasEnCatalogo];
        numRutinas = 0;
    }
   // Añade una rutina al final del catálogo. Si la rutina es null no hace nada,
    //  y si el catálogo está lleno avisa por pantalla y no la añade.

    public boolean agregarRutina(Rutina rutina) {
        // Una rutina null no se añade, y tampoco se avisa
        if (rutina == null) {
            return false;
        }

        if (numRutinas == rutinas.length) {
            System.out.println("No se pueden añadir más rutinas.");
            return false;
        }
// El siguiente hueco libre es justo numRutinas
        rutinas[numRutinas] = rutina;
        numRutinas++;

        return true;
    }
/**
 * Busca las rutinas cuyo nombre contiene el texto, sin mirar mayúsculas ni minúsculas.
 * Devuelve un array del tamaño justo (vacío si no hay ninguna). Con el texto vacío salen todas.
 */
    public Rutina[] buscarRutinaPorNombre(String texto) {
        // Primera vuelta: contamos cuántas coinciden, para crear el array del tamaño justo
        int contador = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i].getNombre().toLowerCase()
                    .contains(texto.toLowerCase())) {
                contador++;
            }
        }

        Rutina[] encontradas = new Rutina[contador];

        int posicion = 0;

        for (int i = 0; i < numRutinas; i++) {
            // Pasamos los dos a minúsculas para que "pierna" encuentre "Pierna"
            if (rutinas[i].getNombre().toLowerCase()
                    .contains(texto.toLowerCase())) {
                encontradas[posicion] = rutinas[i];
                posicion++;
            }
        }

        return encontradas;
    }
/**
 * Guarda todas las rutinas en un fichero, una detrás de otra, con su toRawString().
 * Si el fichero ya existe, se sobrescribe.
 */
        public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
            BufferedWriter escritor = new BufferedWriter(new FileWriter(nombreArchivo));

            for (int i = 0; i < numRutinas; i++) {
                escritor.write(rutinas[i].toRawString());
            }

            escritor.close();
        }
    /**
     * Lee rutinas de un fichero (con el formato de toRawString) y las añade al catálogo.
     * Se salta las líneas en blanco entre rutinas y deja de leer en cuanto el catálogo se llena.
     */
    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        // FileWriter sin "true" borra lo que hubiera y escribe desde cero
        BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));

        String linea;
        // Cada vuelta lee una rutina entera; paramos si el catálogo se llena o se acaba el fichero
        while (!catalogoCompleto() && (linea = lector.readLine()) != null) {
            // Las líneas en blanco entre rutinas no cuentan
            if (linea.trim().isEmpty()) {
                continue;
            }
// La primera línea de cada rutina es su nombre
            String nombre = linea;

            Rutina nueva = new Rutina(nombre, maxEjercicios, maxEstiramientos);
// Ejercicios hasta la línea ESTIRAMIENTOS (si no caben, agregarEjercicio avisa y los descarta)
            while ((linea = lector.readLine()) != null && !linea.equals("ESTIRAMIENTOS")) {
                nueva.agregarEjercicio(linea);
            }
            // Estiramientos hasta la línea =====, que cierra la rutina
            while ((linea = lector.readLine()) != null && !linea.equals("=====")) {
                nueva.agregarEstiramiento(linea);
            }

            agregarRutina(nueva);
        }

        lector.close();
    }
// Dice si el catálogo está lleno.

    public boolean catalogoCompleto() {
        if (numRutinas == rutinas.length) {
            return true;
        } else {
            return false;
        }

    }

    public int numRutinas() {
        return numRutinas;
    }
    /**Quita del catálogo la rutina que sea exactamente ese objeto (no vale otra con el mismo nombre)
     * y mueve las de detrás un hueco hacia delante para no dejar huecos. Si no está, no hace nada.
     */
    public void eliminarRutina(Rutina seleccionada) {
        for (int i = 0; i < numRutinas; i++) {

            if (rutinas[i] == seleccionada) {
                // Corremos las de detrás una posición hacia delante
                for (int j = i; j < numRutinas - 1; j++) {
                    rutinas[j] = rutinas[j + 1];
                }
// La última posición queda libre
                rutinas[numRutinas - 1] = null;
                numRutinas--;

                return;
            }
        }
}
}