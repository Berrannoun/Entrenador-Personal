import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;

public class PlanificadorSemanal {

    private Rutina[] plan;

    public PlanificadorSemanal() {
        // Inicializamos los siete días de la semana
        plan = new Rutina[7];
    }

    public void agregarEntrenamiento(int dia, Rutina rutina) {

        // Comprobamos que el día esté entre 0 y 6
        if (dia < 0 || dia > 6) {
            return;
        }

        // Añadimos o sustituimos la rutina
        // Si rutina es null, el día queda libre
        plan[dia] = rutina;
    }

    @Override
    public String toString() {

        // Calculamos el ancho de las columnas
        int ancho = 10;

        for (int i = 0; i < 7; i++) {
            if (plan[i] != null) {
                int longitud = plan[i].getNombre().length();

                if (longitud + 1 > ancho) {
                    ancho = longitud + 1;
                }
            }
        }

        // Construimos el separador
        StringBuilder separador = new StringBuilder();

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < ancho + 1; j++) {
                separador.append("-");
            }
        }

        // Construimos la tabla
        StringBuilder tabla = new StringBuilder();

        // Primera línea: separador
        tabla.append(separador).append("\n");

        // Segunda línea: nombres de los días
        for (int i = 0; i < 7; i++) {

            String dia = Utilidades.posicionADiaSemana(i);

            tabla.append(" ");
            tabla.append(dia);

            for (int j = 0; j < ancho - dia.length(); j++) {
                tabla.append(" ");
            }
        }

        tabla.append("\n");

        // Tercera línea: separador
        tabla.append(separador).append("\n");

        // Cuarta línea: rutinas
        for (int i = 0; i < 7; i++) {

            String nombre = "";

            if (plan[i] != null) {
                nombre = plan[i].getNombre();
            }

            tabla.append(" ");
            tabla.append(nombre);

            for (int j = 0; j < ancho - nombre.length(); j++) {
                tabla.append(" ");
            }
        }

        tabla.append("\n");

        // Quinta línea: separador
        tabla.append(separador).append("\n");

        // Línea en blanco final
        tabla.append("\n");

        return tabla.toString();
    }

    public void guardarPlanEnArchivo(String nombreArchivo) throws IOException {

        // Utilizamos BufferedWriter para escribir en el archivo
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(nombreArchivo))) {

            for (int i = 0; i < 7; i++) {

                String dia = Utilidades.posicionADiaSemana(i);

                String nombreRutina;

                if (plan[i] != null) {
                    nombreRutina = plan[i].getNombre();
                } else {
                    nombreRutina = "Descanso";
                }

                escritor.write(dia + ": " + nombreRutina + "\n");
            }
        }
    }
}