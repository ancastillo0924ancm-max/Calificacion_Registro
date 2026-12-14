import java.util.Scanner;
import menu.Menu;

public class Proyecto {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] nombres = new String[Menu.ESTUDIANTES];
        double[][] notas = new double[Menu.ESTUDIANTES][Menu.CURSOS];
        double[] promedios = new double[Menu.ESTUDIANTES];

        boolean registrado = false;
        int opcion;

        do {
            Menu.mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    Menu.registrarDatos(scanner, nombres, notas);
                    Menu.calcularPromedios(notas, promedios);
                    registrado = true;
                    break;
                case 2:
                    if (registrado) {
                        Menu.consultarCalificaciones(nombres, notas);
                    } else {
                        System.out.println("Primero registre los datos (opcion 1).");
                    }
                    break;
                case 3:
                    if (registrado) {
                        Menu.buscarEstudiante(scanner, nombres, promedios);
                    } else {
                        System.out.println("Primero registre los datos (opcion 1).");
                    }
                    break;
                case 4:
                    if (registrado) {
                        Menu.modificarNota(scanner, nombres, notas);
                        Menu.calcularPromedios(notas, promedios);
                    } else {
                        System.out.println("Primero registre los datos (opcion 1).");
                    }
                    break;
                case 5:
                    if (registrado) {
                        Menu.mostrarReporte(nombres, notas, promedios);
                    } else {
                        System.out.println("Primero registre los datos (opcion 1).");
                    }
                    break;
                case 6:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida, intente otra vez.");
            }
        } while (opcion != 6);

        scanner.close();
    }
}