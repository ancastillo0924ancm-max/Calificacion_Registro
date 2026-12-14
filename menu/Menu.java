package menu;

import java.util.Scanner;
import calculo.Calculo;

public class Menu {

    public static final int ESTUDIANTES = 10;  
    public static final int CURSOS = 7;        

    public static final String[] MATERIAS = {
        "Matematica", "Lenguaje", "Fisica", "Quimica",
        "Historia", "Ingles", "Biologia"
    };

    public static void mostrarMenu() {
        System.out.println();
        System.out.println(" REGISTRO DE CALIFICACIONES");
        System.out.println("=================================");
        System.out.println("1. Registrar estudiantes");
        System.out.println("2. Consultar calificaciones");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Modificar una nota");
        System.out.println("5. Mostrar reporte");
        System.out.println("6. Salir");
        System.out.println("=================================");
        System.out.print("Seleccione una opcion: ");
    }

    public static void registrarDatos(Scanner sc, String[] nombres, double[][] notas) {
        for (int i = 0; i < ESTUDIANTES; i++) {
            System.out.print("Nombre del estudiante " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();

            for (int j = 0; j < CURSOS; j++) {
                double nota;
                do {
                    System.out.print("   Nota de " + MATERIAS[j] + " (0 a 10): ");
                    nota = sc.nextDouble();
                    if (nota < 0 || nota > 10) {
                        System.out.println("   Nota no valida, intente otra vez.");
                    }
                } while (nota < 0 || nota > 10);
                notas[i][j] = nota;
            }
            sc.nextLine();
        }
    }

    public static void calcularPromedios(double[][] notas, double[] promedios) {
        for (int i = 0; i < ESTUDIANTES; i++) {
            promedios[i] = Calculo.promedioEstudiante(notas[i]);
        }
    }

    public static void consultarCalificaciones(String[] nombres, double[][] notas) {
        System.out.println();
        for (int i = 0; i < ESTUDIANTES; i++) {
            System.out.printf("%-15s", nombres[i]);
            for (int j = 0; j < CURSOS; j++) {
                System.out.printf(" %6.2f", notas[i][j]);
            }
            System.out.println();
        }
    }

    public static int buscarPosicion(String[] nombres, String nombreBuscado) {
        for (int i = 0; i < ESTUDIANTES; i++) {
            if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
                return i;
            }
        }
        return -1;
    }

    public static void buscarEstudiante(Scanner sc, String[] nombres, double[] promedios) {
        System.out.print("Nombre del estudiante a buscar: ");
        String nombre = sc.nextLine();

        int pos = buscarPosicion(nombres, nombre);

        if (pos == -1) {
            System.out.println("Estudiante no encontrado.");
        } else {
            System.out.println("Estudiante: " + nombres[pos]);
            System.out.printf("Promedio: %.2f%n", promedios[pos]);
            System.out.println("Estado: " + Calculo.estado(promedios[pos]));
        }
    }

    public static void modificarNota(Scanner sc, String[] nombres, double[][] notas) {
        System.out.print("Nombre del estudiante: ");
        String nombre = sc.nextLine();

        int pos = buscarPosicion(nombres, nombre);

        if (pos == -1) {
            System.out.println("Estudiante no encontrado.");
            return;
        }

        for (int j = 0; j < CURSOS; j++) {
            System.out.println((j + 1) + ". " + MATERIAS[j]);
        }

        int curso;
        do {
            System.out.print("Nota de que materia desea cambiar (1 a " + CURSOS + "): ");
            curso = sc.nextInt();
            if (curso < 1 || curso > CURSOS) {
                System.out.println("Numero de materia no valido.");
            }
        } while (curso < 1 || curso > CURSOS);

        double nuevaNota;
        do {
            System.out.print("Nueva nota (0 a 10): ");
            nuevaNota = sc.nextDouble();
            if (nuevaNota < 0 || nuevaNota > 10) {
                System.out.println("Nota no valida, intente otra vez.");
            }
        } while (nuevaNota < 0 || nuevaNota > 10);
        sc.nextLine();

        notas[pos][curso - 1] = nuevaNota;
        System.out.println("Nota modificada correctamente.");
    }

    public static void mostrarReporte(String[] nombres, double[][] notas, double[] promedios) {
        System.out.println();
        System.out.println("-------------------------------- REPORTE --------------------------------");
        System.out.printf("%-15s", "Nombre");
        for (int j = 0; j < CURSOS; j++) {
            System.out.printf(" %6s", "M" + (j + 1));
        }
        System.out.printf(" %9s  %s%n", "Promedio", "Estado");

        for (int i = 0; i < ESTUDIANTES; i++) {
            System.out.printf("%-15s", nombres[i]);
            for (int j = 0; j < CURSOS; j++) {
                System.out.printf(" %6.2f", notas[i][j]);
            }
            System.out.printf(" %9.2f  %s%n", promedios[i], Calculo.estado(promedios[i]));
        }

        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("Promedio general: %.2f%n", Calculo.promedioCurso(promedios));
        System.out.printf("Nota maxima: %.2f%n", Calculo.notaMaxima(notas));
        System.out.printf("Nota minima: %.2f%n", Calculo.notaMinima(notas));

        System.out.println();
        for (int j = 0; j < CURSOS; j++) {
            System.out.println("M" + (j + 1) + " = " + MATERIAS[j]);
        }
    }
}