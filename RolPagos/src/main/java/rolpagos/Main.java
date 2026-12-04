package rolpagos;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        try {
            System.out.println("SISTEMA DE ROL DE PAGOS DOCENTE");

            System.out.print("Ingrese el nombre del docente: ");
            String nombre = sc.nextLine().trim();

            System.out.print("Ingrese la cédula (10 dígitos): ");
            String cedula = sc.nextLine().trim();

            System.out.print("Ingrese la carrera (TSDS/TIOT): ");
            String carrera = sc.nextLine().trim();

            System.out.print("Ingrese el número de hijos: ");
            int hijos = Integer.parseInt(sc.nextLine().trim());

            System.out.print("¿Tiene estudios de cuarto nivel? (si/no): ");
            String respuesta = sc.nextLine().trim();
            boolean cuartoNivel = respuesta.equalsIgnoreCase("si")
                    || respuesta.equalsIgnoreCase("sí");

            System.out.print("Ingrese el mes del rol (1-12): ");
            int mes = Integer.parseInt(sc.nextLine().trim());

            Docente docente = new Docente(
                    nombre, cedula, carrera, hijos, cuartoNivel, mes
            );

            docente.calcularPago();
            docente.imprimirRol();

        } catch (NumberFormatException e) {
            System.out.println("Error: ingrese números válidos en hijos y mes.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
