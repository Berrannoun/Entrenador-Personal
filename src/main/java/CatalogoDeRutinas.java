import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;

public class CatalogoDeRutinas {
    private Rutina[] rutinas;
    private int numRutinas;

    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        rutinas = new Rutina[maxRutinasEnCatalogo];
        numRutinas = 0;
    }

    public boolean agregarRutina(Rutina rutina) {
        if (rutina == null) {
            return false;
        }

        if (numRutinas == rutinas.length) {
            System.out.println("No se pueden añadir más rutinas.");
            return false;
        }

        rutinas[numRutinas] = rutina;
        numRutinas++;

        return true;
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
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
            if (rutinas[i].getNombre().toLowerCase()
                    .contains(texto.toLowerCase())) {
                encontradas[posicion] = rutinas[i];
                posicion++;
            }
        }

        return encontradas;
    }

        public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
            BufferedWriter escritor = new BufferedWriter(new FileWriter(nombreArchivo));

            for (int i = 0; i < numRutinas; i++) {
                escritor.write(rutinas[i].toRawString());
            }

            escritor.close();
        }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {

        BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));

        String linea;

        while (!catalogoCompleto() && (linea = lector.readLine()) != null) {

            if (linea.trim().isEmpty()) {
                continue;
            }

            String nombre = linea;

            Rutina nueva = new Rutina(nombre, maxEjercicios, maxEstiramientos);

            while ((linea = lector.readLine()) != null && !linea.equals("ESTIRAMIENTOS")) {
                nueva.agregarEjercicio(linea);
            }

            while ((linea = lector.readLine()) != null && !linea.equals("=====")) {
                nueva.agregarEstiramiento(linea);
            }

            agregarRutina(nueva);
        }

        lector.close();
    }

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

    public void eliminarRutina(Rutina seleccionada) {
        for (int i = 0; i < numRutinas; i++) {

            if (rutinas[i] == seleccionada) {

                for (int j = i; j < numRutinas - 1; j++) {
                    rutinas[j] = rutinas[j + 1];
                }

                rutinas[numRutinas - 1] = null;
                numRutinas--;

                return;
            }
        }
}
}