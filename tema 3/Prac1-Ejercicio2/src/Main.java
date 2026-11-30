import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> numeros = new ArrayList<>();

        System.out.println("=== CARGA INICIAL DE VALORES REALES ===");
        boolean continuar = true;
        while (continuar) {
            double valor = leerDouble(sc, "Introduce un número real: ");
            numeros.add(valor);

            System.out.print("¿Deseas introducir otro número? (s/n): ");
            String respuesta = sc.next().trim().toLowerCase();
            if (!respuesta.equals("s") && !respuesta.equals("si") && !respuesta.equals("sí")) {
                continuar = false;
            }
        }

        char opcion = ' ';
        while (opcion != 'j') {
            mostrarMenu();
            System.out.print("Elige una opción (a-j): ");
            String entrada = sc.next().trim().toLowerCase();
            opcion = entrada.isEmpty() ? ' ' : entrada.charAt(0);

            switch (opcion) {
                case 'a':
                    mostrarMaxMin(numeros);
                    break;
                case 'b':
                    buscarNumero(sc, numeros);
                    break;
                case 'c':
                    buscarYBorrarNumero(sc, numeros);
                    break;
                case 'd':
                    convertirAArray(numeros);
                    break;
                case 'e':
                    mostrarTamanoSiNoVacio(numeros);
                    break;
                case 'f':
                    insertarAlFinal(sc, numeros);
                    break;
                case 'g':
                    insertarEnPosicion(sc, numeros);
                    break;
                case 'h':
                    borrarEnPosicion(sc, numeros);
                    break;
                case 'i':
                    calcularSumaYMedia(numeros);
                    break;
                case 'j':
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        }

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ DE OPERACIONES ---");
        System.out.println("a) Visualizar el valor máximo y el mínimo.");
        System.out.println("b) Solicitar un número y buscarlo.");
        System.out.println("c) Solicitar un número, buscarlo y borrarlo.");
        System.out.println("d) Convertir el ArrayList en un array.");
        System.out.println("e) Si no está vacío, mostrar el número de elementos que contiene.");
        System.out.println("f) Insertar un nuevo elemento por el final.");
        System.out.println("g) Insertar un nuevo elemento en la posición indicada.");
        System.out.println("h) Borrar un elemento de una posición concreta.");
        System.out.println("i) Calcular la suma y la media aritmética.");
        System.out.println("j) Finalizar.");
    }


    private static void mostrarMaxMin(ArrayList<Double> lista) {
        if (lista.isEmpty()) {
            System.out.println("El ArrayList está vacío. No hay máximo ni mínimo.");
        } else {
            double max = lista.get(0);
            double min = lista.get(0);
            for (double num : lista) {
                if (num > max) {
                    max = num;
                }
                if (num < min) {
                    min = num;
                }
            }
            System.out.println("Valor máximo: " + max);
            System.out.println("Valor mínimo: " + min);
        }
    }


    private static void buscarNumero(Scanner sc, ArrayList<Double> lista) {
        double objetivo = leerDouble(sc, "Introduce el número a buscar: ");
        if (lista.contains(objetivo)) {
            System.out.println("El número " + objetivo + " SÍ se encuentra en el ArrayList.");
        } else {
            System.out.println("El número " + objetivo + " NO se encuentra en el ArrayList.");
        }
    }


    private static void buscarYBorrarNumero(Scanner sc, ArrayList<Double> lista) {
        double objetivo = leerDouble(sc, "Introduce el número a buscar y borrar: ");
        if (lista.remove(objetivo)) {
            System.out.println("Se ha eliminado la primera ocurrencia de " + objetivo + ".");
        } else {
            System.err.println("Error: el número " + objetivo + " no se ha encontrado en la lista.");
        }
    }


    private static void convertirAArray(ArrayList<Double> lista) {
        Double[] arrayObjetos = lista.toArray(new Double[0]);
        double[] arrayPrimitivo = new double[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            arrayPrimitivo[i] = lista.get(i);
        }
        System.out.println("Array generado (Double[]): " + Arrays.toString(arrayObjetos));
        System.out.println("Array primitivo (double[]): " + Arrays.toString(arrayPrimitivo));
    }


    private static void mostrarTamanoSiNoVacio(ArrayList<Double> lista) {
        if (!lista.isEmpty()) {
            System.out.println("El ArrayList contiene " + lista.size() + " elementos.");
        } else {
            System.out.println("El ArrayList está vacío.");
        }
    }


    private static void insertarAlFinal(Scanner sc, ArrayList<Double> lista) {
        double valor = leerDouble(sc, "Introduce el nuevo valor para insertar al final: ");
        lista.add(valor);
        System.out.println("Elemento insertado al final. Lista actual: " + lista);
    }


    private static void insertarEnPosicion(Scanner sc, ArrayList<Double> lista) {
        int pos = leerEntero(sc, "Introduce la posición (0 a " + lista.size() + "): ");
        if (pos < 0 || pos > lista.size()) {
            System.out.println("Posición fuera de rango.");
        } else {
            double valor = leerDouble(sc, "Introduce el valor a insertar: ");
            lista.add(pos, valor);
            System.out.println("Elemento insertado en la posición " + pos + ". Lista actual: " + lista);
        }
    }


    private static void borrarEnPosicion(Scanner sc, ArrayList<Double> lista) {
        if (lista.isEmpty()) {
            System.out.println("El ArrayList está vacío, no se puede borrar nada.");
        } else {
            int pos = leerEntero(sc, "Introduce la posición a borrar (0 a " + (lista.size() - 1) + "): ");
            if (pos < 0 || pos >= lista.size()) {
                System.out.println("Posición fuera de rango.");
            } else {
                double eliminado = lista.remove(pos);
                System.out.println("Eliminado el elemento " + eliminado + " de la posición " + pos + ".");
            }
        }
    }


    private static void calcularSumaYMedia(ArrayList<Double> lista) {
        if (lista.isEmpty()) {
            System.out.println("El ArrayList está vacío. Suma = 0.0, Media no definida.");
        } else {
            double suma = 0;
            for (double num : lista) {
                suma += num;
            }
            double media = suma / lista.size();
            System.out.println("Suma total: " + suma);
            System.out.println("Media aritmética: " + media);
        }
    }


    private static double leerDouble(Scanner sc, String mensaje) {
        double resultado = 0;
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);
            try {
                resultado = sc.nextDouble();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada no válida. Introduce un número real (ej. 12.5 o 12,5 según configuración local).");
                sc.next();
            }
        }
        return resultado;
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        int resultado = 0;
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);
            try {
                resultado = sc.nextInt();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada no válida. Introduce un número entero.");
                sc.next();
            }
        }
        return resultado;
    }
}