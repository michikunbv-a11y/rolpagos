package rolpagos;

public abstract class Empleado implements Pagable {
    private String nombre;
    private String cedula;

    public Empleado(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public abstract String tipo();
}
