import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    static final String[] asignaturasValidas = {
            "PROG", "LM", "ED", "BD", "I", "IPE1", "DIGI", "SOS"
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> nombres = new ArrayList<>();
        ArrayList<ArrayList<String>> asignaturas = new ArrayList<>();
        ArrayList<ArrayList<Integer>> notas = new ArrayList<>();

        System.out.println("PROGRAMA DE GESTIÓN DE NOTAS");


        boolean masAlumnos = true;
        while (masAlumnos) {
            System.out.print("Nombre del alumno/a: ");
            String nombreAlumno = sc.nextLine().trim();
            nombres.add(nombreAlumno);

            ArrayList<String> asignaturasAlumno = new ArrayList<>();
            ArrayList<Integer> notasAlumno = new ArrayList<>();

            boolean masAsignaturas = true;
            while (masAsignaturas) {
                String codAsig = "";
                boolean asignaturaCorrecta = false;

                while (!asignaturaCorrecta) {
                    System.out.print("Introduce asignatura válida " + Arrays.toString(asignaturasValidas) + ": ");
                    codAsig = sc.nextLine().trim().toUpperCase();

                    if (!esAsignaturaValida(codAsig)) {
                        System.out.println("Error: Asignatura no válida.");
                    } else if (asignaturasAlumno.contains(codAsig)) {
                        System.out.println("Error: El alumno ya tiene nota en esa asignatura.");
                    } else {
                        asignaturaCorrecta = true;
                    }
                }

                int nota = -1;
                boolean notaCorrecta = false;

                while (!notaCorrecta) {
                    System.out.print("Introduce la nota para " + codAsig + " (0-10): ");
                    try {
                        nota = Integer.parseInt(sc.nextLine().trim());
                        if (nota >= 0 && nota <= 10) {
                            notaCorrecta = true;
                        } else {
                            System.out.println("Error: La nota debe estar entre 0 y 10.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Introduce un número entero válido.");
                    }
                }

                asignaturasAlumno.add(codAsig);
                notasAlumno.add(nota);

                System.out.print("¿Matricular otra asignatura para " + nombreAlumno + "? (s/n): ");
                masAsignaturas = sc.nextLine().trim().equalsIgnoreCase("s");
            }

            asignaturas.add(asignaturasAlumno);
            notas.add(notasAlumno);

            System.out.print("¿Deseas introducir otro alumno/a? (s/n): ");
            masAlumnos = sc.nextLine().trim().equalsIgnoreCase("s");
        }

        System.out.println("RESULTADOS");

        System.out.println("Nota media por alumno/a:");
        for (int i = 0; i < nombres.size(); i++) {
            double sumaAlumno = 0;
            int totalAsignaturas = notas.get(i).size();
            StringBuilder detalleNotas = new StringBuilder();

            for (int j = 0; j < totalAsignaturas; j++) {
                sumaAlumno += notas.get(i).get(j);

                detalleNotas.append(asignaturas.get(i).get(j))
                        .append(": ")
                        .append(notas.get(i).get(j));

                if (j < totalAsignaturas - 1) {
                    detalleNotas.append(", ");
                }

            }

            double mediaAlumno = (totalAsignaturas > 0) ? (sumaAlumno / totalAsignaturas) : 0;
            System.out.printf("Alumno/a: %-15s | Media: %5.2f | Notas: [%s]%n",
                    nombres.get(i), mediaAlumno, detalleNotas.toString());
        }


        System.out.println("Nota media en Programación (PROG)");
        double sumaProg = 0;
        int contadorProg = 0;

        for (int i = 0; i < asignaturas.size(); i++) {
            for (int j = 0; j < asignaturas.get(i).size(); j++) {
                if (asignaturas.get(i).get(j).equals("PROG")) {
                    sumaProg += notas.get(i).get(j);
                    contadorProg++;
                }
            }
        }

        if (contadorProg > 0) {
            System.out.printf("Nota media de PROG (%d alumnos matriculados): %.2f%n",
                    contadorProg, (sumaProg / contadorProg));
        } else {
            System.out.println("Ningún alumno/a está matriculado en PROG.");
        }

        sc.close();
    }

    public static boolean esAsignaturaValida(String asignatura) {
        boolean encontrada = false;
        int i = 0;
        while (i < asignaturasValidas.length && !encontrada) {
            if (asignaturasValidas[i].equals(asignatura)) {
                encontrada = true;
            }
            i++;
        }
        return encontrada;
    }
}