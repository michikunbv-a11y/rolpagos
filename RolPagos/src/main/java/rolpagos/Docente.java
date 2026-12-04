package rolpagos;

import java.util.Locale;


public class Docente extends Empleado {
    private static final double SUBSIDIO_POR_HIJO = 6.50;
    private static final double PORCENTAJE_IESS = 0.0996;
    private static final double COMPENSACION_ANUAL_CUARTO_NIVEL = 250.00;

    private static final double DECIMO_CUARTO = 482.00;

    private final String carrera;
    private final int numeroHijos;
    private final boolean cuartoNivel;
    private final int mes;

    private double sueldoBase;
    private double subsidio;
    private double bonificacionProvincia;
    private double compensacionMensual;
    private double decimoTercero;
    private double decimoCuarto;
    private double descuentoIess;
    private double totalIngresos;
    private double totalDescuentos;
    private double totalPagar;

    public Docente(String nombre, String cedula, String carrera,
                   int numeroHijos, boolean cuartoNivel, int mes) {
        super(nombre, cedula);

        if (cedula == null || !cedula.matches("\\d{10}")) {
            throw new IllegalArgumentException("La cédula debe tener 10 dígitos.");
        }
        if (numeroHijos < 0) {
            throw new IllegalArgumentException("El número de hijos no puede ser negativo.");
        }
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("El mes debe estar entre 1 y 12.");
        }

        this.carrera = carrera.trim().toUpperCase();
        this.numeroHijos = numeroHijos;
        this.cuartoNivel = cuartoNivel;
        this.mes = mes;
    }

    @Override
    public String tipo() {
        return "Docente";
    }

    @Override
    public double calcularPago() {
 
        if (carrera.equals("TSDS")) {
            sueldoBase = 1200.00;
        } else if (carrera.equals("TIOT")) {
            sueldoBase = 1086.00;
        } else {
            throw new IllegalArgumentException("La carrera debe ser TSDS o TIOT.");
        }

        subsidio = numeroHijos * SUBSIDIO_POR_HIJO;

        String codigoProvincia = getCedula().substring(0, 2);
        if (codigoProvincia.equals("10")) {
            bonificacionProvincia = sueldoBase * 0.1250;
        } else {
            bonificacionProvincia = sueldoBase * 0.1725;
        }

        compensacionMensual = cuartoNivel
                ? COMPENSACION_ANUAL_CUARTO_NIVEL / 12.0
                : 0.0;

        decimoTercero = (mes == 12) ? sueldoBase : 0.0;
        decimoCuarto = (mes == 8) ? DECIMO_CUARTO : 0.0;

    
        double baseIess = sueldoBase + subsidio + bonificacionProvincia;
        descuentoIess = baseIess * PORCENTAJE_IESS;

        totalIngresos = sueldoBase + subsidio + bonificacionProvincia
                + compensacionMensual + decimoTercero + decimoCuarto;
        totalDescuentos = descuentoIess;
        totalPagar = totalIngresos - totalDescuentos;

        return totalPagar;
    }

    public void imprimirRol() {
  
        calcularPago();

        String nombreMes = obtenerNombreMes(mes);

    
        System.out.println("ROL DE PAGOS");
 
        System.out.println("Tipo de empleado: " + tipo());
        System.out.println("Docente:          " + getNombre());
        System.out.println("Cédula:           " + getCedula());
        System.out.println("Carrera:          " + carrera);
        System.out.println("Mes:              " + nombreMes);
        System.out.println("Cuarto nivel:     " + (cuartoNivel ? "Sí" : "No"));

        System.out.println("\nINGRESOS");
        imprimirDetalle("Sueldo base", sueldoBase);
        imprimirDetalle("Subsidio por hijos", subsidio);
        imprimirDetalle("Bonificación provincial", bonificacionProvincia);
        imprimirDetalle("Compensación mensual 4to nivel", compensacionMensual);
        imprimirDetalle("Décimo tercer sueldo", decimoTercero);
        imprimirDetalle("Décimo cuarto sueldo", decimoCuarto);
        imprimirDetalle("TOTAL INGRESOS", totalIngresos);

        System.out.println("\nDESCUENTOS");
        imprimirDetalle("IESS (9,96%)", descuentoIess);
        imprimirDetalle("TOTAL DESCUENTOS", totalDescuentos);

 
        imprimirDetalle("TOTAL A RECIBIR", totalPagar);

    }

    private void imprimirDetalle(String concepto, double valor) {
        System.out.printf(Locale.US, "%-34s $%10.2f%n", concepto + ":", valor);
    }

    private String obtenerNombreMes(int mes) {
        String[] meses = {
            "", "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
            "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
        };
        return meses[mes];
    }
}
