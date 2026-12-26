import java.io.IOException;
import java.util.Scanner;

public class InterfazUsuario {

    private CatalogoDeRutinas catalogo;
    private PlanificadorSemanal planificador;
    // Con estos máximos se crean las rutinas nuevas y las que se cargan de fichero
    private int maxEjercicios;
    private int maxEstiramientos;
    // Crea la interfaz con un catálogo vacío y un planificador sin entrenamientos.

    public InterfazUsuario(int maxEjercicios, int maxEstiramientos,
                           int maxRutinasEnCatalogo) {
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        this.catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        this.planificador = new PlanificadorSemanal();
    }


    public InterfazUsuario(int maxEjercicios, int maxEstiramientos,
                           int maxRutinasEnCatalogo, String archivoRutinas) {
        // this(...) llama al otro constructor para no repetir código
        this(maxEjercicios, maxEstiramientos, maxRutinasEnCatalogo);
// Mismos mensajes que la opción 5 del menú
        try {
            catalogo.cargarRutinasDeArchivo(
                    archivoRutinas, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + archivoRutinas);
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo.");
        }
    }
// Arranca el programa: crea el Scanner del teclado y enseña el menú principal.
    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        menuPrincipal(scanner);
    }

    private void menuPrincipal(Scanner scanner) {
        while (true) {
            System.out.println("--- Menú Principal ---");
            System.out.println("1. Agregar Rutina");
            System.out.println("2. Consultar/Editar Rutina");
            System.out.println("3. Planificar Entrenamientos");
            System.out.println("4. Guardar Rutinas");
            System.out.println("5. Cargar Rutinas");
            System.out.println("6. Guardar Plan Semanal");
            System.out.println("7. Salir");
            System.out.println();

            int opcion;
            // Pedimos la opción hasta que sea un número del 1 al 7
            while (true) {
                System.out.print("Elige una opción: ");
                // Si ya no queda nada que leer, salimos del programa
                if (!scanner.hasNextLine()) {
                    return;
                }

                String entrada = scanner.nextLine().trim();

                try {
                    opcion = Integer.parseInt(entrada);
                    if (opcion >= 1 && opcion <= 7) {
                        break;
                    }
                } catch (NumberFormatException ignored) {
                    // La entrada no es un número.
                }
            }
            // Cada opción llama a su método
            switch (opcion) {
                case 1:
                    agregarRutina(scanner);
                    break;
                case 2:
                    consultarRutina(scanner);
                    break;
                case 3:
                    planificarEntrenamientos(scanner);
                    break;
                case 4:
                    guardarRutinas(scanner);
                    break;
                case 5:
                    cargarRutinas(scanner);
                    break;
                case 6:
                    guardarPlanSemanal(scanner);
                    break;
                case 7:
                    return;
                default:
                    break;
            }
        }
    }
/**
 * Opción 1: pide el nombre, los ejercicios y los estiramientos (hasta escribir "fin")
 * y mete la rutina nueva en el catálogo.
 */
    private void agregarRutina(Scanner scanner) {
        System.out.print("Nombre de la rutina: ");

        if (!scanner.hasNextLine()) {
            return;
        }

        String nombre = scanner.nextLine();
        Rutina nueva = new Rutina(
                nombre, maxEjercicios, maxEstiramientos);

        System.out.println(
                "Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar):");
        // Se lee hasta "fin" aunque ya no quepan más: agregarEjercicio avisa y descarta los que sobran
        while (scanner.hasNextLine()) {
            String ejercicio = scanner.nextLine();

            if (ejercicio.equalsIgnoreCase("fin")) {
                break;
            }

            nueva.agregarEjercicio(ejercicio);
        }

        System.out.println(
                "Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar):");

        while (scanner.hasNextLine()) {
            String estiramiento = scanner.nextLine();

            if (estiramiento.equalsIgnoreCase("fin")) {
                break;
            }

            nueva.agregarEstiramiento(estiramiento);
        }
        // Si el catálogo está lleno, agregarRutina devuelve false
        if (catalogo.agregarRutina(nueva)) {
            System.out.println("¡Rutina agregada exitosamente!");
        } else {
            System.out.println("No se pudo añadir la rutina.");
        }
    }
//Opción 2: busca una rutina y, si el usuario elige una, enseña el menú para editarla.
    private void consultarRutina(Scanner scanner) {
        Rutina seleccionada = buscarRutinaPorNombre(scanner);

        if (seleccionada != null) {
            editarRutina(scanner, seleccionada);
        }
    }
/**
 * Pide un texto, enseña las rutinas cuyo nombre lo contiene y deja elegir una.
 * Devuelve null si el usuario escribe -FIN- o si no se encuentra ninguna.
 */
    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        System.out.print(
                "Introduce el texto de la rutina a buscar (-FIN- para volver): ");

        if (!scanner.hasNextLine()) {
            return null;
        }

        String texto = scanner.nextLine();

        if (texto.equalsIgnoreCase("-FIN-")) {
            return null;
        }

        Rutina[] encontradas = catalogo.buscarRutinaPorNombre(texto);

        if (encontradas == null || encontradas.length == 0) {
            System.out.println("No se encontraron rutinas.");
            return null;
        }

        System.out.println("Rutinas encontradas:");
        // Las enseñamos numeradas desde 1
        for (int i = 0; i < encontradas.length; i++) {
            System.out.println((i + 1) + ". " + encontradas[i].getNombre());
        }

        return seleccionarRutina(scanner, encontradas);
    }
//Pide el número de una de las rutinas encontradas hasta que sea válido.
    private Rutina seleccionarRutina(Scanner scanner, Rutina[] encontradas) {
        while (true) {
            System.out.print("Elige una rutina: ");

            if (!scanner.hasNextLine()) {
                return null;
            }

            String entrada = scanner.nextLine().trim();

            try {
                int opcion = Integer.parseInt(entrada);

                if (opcion >= 1 && opcion <= encontradas.length) {
                    return encontradas[opcion - 1];
                }
            } catch (NumberFormatException ignored) {
                // Se vuelve a pedir la selección.
            }
        }
    }

    private void editarRutina(Scanner scanner, Rutina rutina) {
        System.out.println(rutina);

        System.out.println("1. Añadir ejercicio");
        System.out.println("2. Añadir estiramiento");
        System.out.println("3. Eliminar rutina");
        System.out.println("4. Volver");

        while (true) {
            if (!scanner.hasNextLine()) {
                return;
            }

            String entrada = scanner.nextLine().trim();

            int opcion;

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Introduce el ejercicio a añadir: ");

                    if (scanner.hasNextLine()) {
                        rutina.agregarEjercicio(scanner.nextLine());
                    }
                    return;

                case 2:
                    System.out.print("Introduce el estiramiento a añadir: ");

                    if (scanner.hasNextLine()) {
                        rutina.agregarEstiramiento(scanner.nextLine());
                    }
                    return;

                case 3:
                    catalogo.eliminarRutina(rutina);
                    System.out.println("Rutina eliminada.");
                    return;

                case 4:
                    return;

                default:
                    break;
            }
        }
    }
 //Opción 3: enseña el plan de la semana, pide un día y una rutina y planifica esa rutina para ese día.
    private void planificarEntrenamientos(Scanner scanner) {
        System.out.println(
                "Planificación de entrenamientos para la semana:");
        // print y no println: la tabla ya termina con una línea en blanc
        System.out.print(planificador);

        while (true) {
            System.out.print(
                    "Introduce el día de la semana (L, M, X, J, V, S, D): ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String dia = scanner.nextLine().trim();
            int posicion = Utilidades.diaSemanaAPosicion(dia);

            if (posicion == -1) {
                continue;
            }
            // La rutina se busca y se elige igual que en la opción 2
            Rutina seleccionada = buscarRutinaPorNombre(scanner);

            if (seleccionada == null) {
                return;
            }

            planificador.agregarEntrenamiento(posicion, seleccionada);

            System.out.println(
                    "Rutina planificada para "
                            + Utilidades.posicionADiaSemana(posicion));
            return;
        }
    }
// Opción 4: pide un nombre de fichero y guarda en él todas las rutinas del catálogo.
    private void guardarRutinas(Scanner scanner) {
        System.out.print(
                "Introduce el nombre del archivo donde guardar las rutinas: ");

        if (!scanner.hasNextLine()) {
            return;
        }

        String archivo = scanner.nextLine();

        try {
            catalogo.guardarRutinasEnArchivo(archivo);
            System.out.println("Rutinas guardadas en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
//Opción 5: pide la ruta de un fichero y añade al catálogo las rutinas que
    private void cargarRutinas(Scanner scanner) {
        System.out.print(
                "Introduce la ruta del archivo de donde cargar las rutinas: ");

        if (!scanner.hasNextLine()) {
            return;
        }

        String archivo = scanner.nextLine();

        try {
            catalogo.cargarRutinasDeArchivo(
                    archivo, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + archivo);
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo.");
        }
    }
    //Opción 6: pide un nombre de fichero y guarda en él el plan de la semana.
    private void guardarPlanSemanal(Scanner scanner) {
        System.out.print(
                "Introduce el nombre del archivo donde guardar el plan semanal: ");

        if (!scanner.hasNextLine()) {
            return;
        }

        String archivo = scanner.nextLine();

        try {
            planificador.guardarPlanEnArchivo(archivo);
            System.out.println("Plan semanal guardado en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
}