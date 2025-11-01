public class Empleado extends Persona {
    String codigo, fechaIngreso, area, cargo;
    int horasExtras;

    public Empleado(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad,
                    String codigo, int horasExtras, String fechaIngreso, String area, String cargo) {
        super(dni, nombre, apellido, fechaNacimiento, direccion, ciudad);
        this.codigo = codigo;
        this.horasExtras = horasExtras;
        this.fechaIngreso = fechaIngreso;
        this.area = area;
        this.cargo = cargo;
    }

    @Override
    public void imprimir() {
        System.out.println("\nEMPLEADO");
        super.imprimir();
        System.out.println("Código: " + codigo);
        System.out.println("Horas extras: " + horasExtras);
        System.out.println("Ingreso: " + fechaIngreso);
        System.out.println("Área: " + area);
        System.out.println("Cargo: " + cargo);
    }
}
