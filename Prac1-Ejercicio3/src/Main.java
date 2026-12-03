import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            abrirMercado(sc);
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }
    }

    public static void abrirMercado(Scanner sc) {
        Set<String> porteros = new TreeSet<>();
        Set<String> defensas = new TreeSet<>();
        Set<String> centrocampistas = new TreeSet<>();
        Set<String> delanteros = new TreeSet<>();

        int opcion = -1;

        while (opcion != 0) {
            mostrarMenuPrincipal();
            opcion = leerOpcionValida(sc, 0, 5);

            switch (opcion) {
                case 1:
                    gestionarRol(sc, "Porteros", porteros, defensas, centrocampistas, delanteros);
                    break;
                case 2:
                    gestionarRol(sc, "Defensas", defensas, porteros, centrocampistas, delanteros);
                    break;
                case 3:
                    gestionarRol(sc, "Centrocampistas", centrocampistas, porteros, defensas, delanteros);
                    break;
                case 4:
                    gestionarRol(sc, "Delanteros", delanteros, porteros, defensas, centrocampistas);
                    break;
                case 5:
                    mostrarTodos(porteros, defensas, centrocampistas, delanteros);
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no reconocida.");
                    break;
            }
        }
    }

    public static void mostrarMenuPrincipal() {
        System.out.println("*** MERCADO DE INVIERNO ***");
        System.out.println("[1]. Gestionar Porteros");
        System.out.println("[2]. Gestionar Defensas");
        System.out.println("[3]. Gestionar Centrocampistas");
        System.out.println("[4]. Gestionar Delanteros");
        System.out.println("[5]. Ver todos los jugadores disponibles");
        System.out.println("[0]. Salir");
        System.out.print("Elige una opción [0-5]: ");
    }

    public static void gestionarRol(Scanner sc, String nombreRol, Set<String> conjuntoActual,
                                    Set<String> otro1, Set<String> otro2, Set<String> otro3) {
        int subOpcion = -1;

        while (subOpcion != 0) {
            mostrarSubMenu(nombreRol, conjuntoActual.size());
            subOpcion = leerOpcionValida(sc, 0, 4);

            switch (subOpcion) {
                case 1:
                    darDeAlta(sc, conjuntoActual, otro1, otro2, otro3);
                    break;
                case 2:
                    darDeBaja(sc, conjuntoActual);
                    break;
                case 3:
                    modificarJugador(sc, conjuntoActual, otro1, otro2, otro3);
                    break;
                case 4:
                    listarRol(nombreRol, conjuntoActual);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no reconocida.");
                    break;
            }
        }
    }

    public static void mostrarSubMenu(String nombreRol, int cantidad) {
        System.out.println("\n--- Gestión de " + nombreRol + " (" + cantidad + " disponibles) ---");
        System.out.println("[1]. Alta de jugador");
        System.out.println("[2]. Baja de jugador");
        System.out.println("[3]. Modificar nombre de jugador");
        System.out.println("[4]. Listar " + nombreRol.toLowerCase());
        System.out.println("[0]. Volver al menú principal");
        System.out.print("Elige una opción (0-4): ");
    }

    public static void darDeAlta(Scanner sc, Set<String> destino,
                                 Set<String> otro1, Set<String> otro2, Set<String> otro3) {
        String nombre = leerNombreValido(sc, "Nombre del jugador a dar de alta: ");

        if (existeEnMercado(nombre, destino, otro1, otro2, otro3)) {
            System.out.println("El jugador '" + nombre + "' ya está registrado en el mercado.");
        } else if (destino.add(nombre)) {
            System.out.println("Jugador '" + nombre + "' añadido correctamente.");
        }
    }

    public static void darDeBaja(Scanner sc, Set<String> conjunto) {
        if (conjunto.isEmpty()) {
            System.out.println("No hay jugadores en este rol para dar de baja.");
        } else {
            String nombre = leerNombreValido(sc, "Nombre del jugador a dar de baja: ");

            if (conjunto.remove(nombre)) {
                System.out.println("Jugador '" + nombre + "' dado de baja correctamente.");
            } else {
                System.out.println("No se encontró a '" + nombre + "' en este rol.");
            }
        }
    }

    public static void modificarJugador(Scanner sc, Set<String> conjunto,
                                        Set<String> otro1, Set<String> otro2, Set<String> otro3) {
        if (conjunto.isEmpty()) {
            System.out.println("No hay jugadores en este rol para modificar.");
        } else {
            String nombreActual = leerNombreValido(sc, "Nombre actual del jugador: ");

            if (!conjunto.contains(nombreActual)) {
                System.out.println("El jugador '" + nombreActual + "' no existe en este rol.");
            } else {
                String nuevoNombre = leerNombreValido(sc, "Nuevo nombre para el jugador: ");

                if (!nombreActual.equals(nuevoNombre)
                        && existeEnMercado(nuevoNombre, conjunto, otro1, otro2, otro3)) {
                    System.out.println("Ya existe otro jugador llamado '" + nuevoNombre + "' en el mercado.");
                } else {
                    conjunto.remove(nombreActual);
                    conjunto.add(nuevoNombre);
                    System.out.println("Jugador modificado y reordenado correctamente.");
                }
            }
        }
    }

    public static void listarRol(String nombreRol, Set<String> conjunto) {
        if (conjunto.isEmpty()) {
            System.out.println(nombreRol + ": [Sin jugadores disponibles]");
        } else {
            System.out.println(nombreRol + ": " + conjunto);
        }
    }

    public static boolean existeEnMercado(String nombre, Set<String> c1, Set<String> c2,
                                          Set<String> c3, Set<String> c4) {
        Set<String> unionMercado = new TreeSet<>(c1);
        unionMercado.addAll(c2);
        unionMercado.addAll(c3);
        unionMercado.addAll(c4);

        return unionMercado.contains(nombre);
    }

    public static void mostrarTodos(Set<String> porteros, Set<String> defensas,
                                    Set<String> centrocampistas, Set<String> delanteros) {
        Set<String> total = new TreeSet<>(porteros);
        total.addAll(defensas);
        total.addAll(centrocampistas);
        total.addAll(delanteros);

        System.out.println("\n=== RESUMEN DEL MERCADO (" + total.size() + " jugadores) ===");
        System.out.println("Porteros:        " + porteros);
        System.out.println("Defensas:        " + defensas);
        System.out.println("Centrocampistas: " + centrocampistas);
        System.out.println("Delanteros:      " + delanteros);
        System.out.println("Todos (A-Z):     " + total);
    }

    public static int leerOpcionValida(Scanner sc, int min, int max) {
        int numero = -1;
        boolean valido = false;

        while (!valido) {
            try {
                numero = Integer.parseInt(sc.nextLine().trim());
                if (numero >= min && numero <= max) {
                    valido = true;
                } else {
                    System.out.print("Fuera de rango. Introduce un número entre " + min + " y " + max + ": ");
                }
            } catch (NumberFormatException | InputMismatchException e) {
                System.out.print("Entrada inválida. Introduce un número entero (" + min + "-" + max + "): ");
            }
        }
        return numero;
    }

    public static String leerNombreValido(Scanner sc, String mensaje) {
        String texto = "";
        boolean valido = false;

        while (!valido) {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Error: el nombre no puede estar vacío.");
            } else if (!texto.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ\\s'-]+")) {
                System.out.println("Error: el nombre solo debe contener letras.");
            } else {
                valido = true;
            }
        }
        return texto;
    }
}