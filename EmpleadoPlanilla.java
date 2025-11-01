public class EmpleadoPlanilla extends Empleado {
    double salario, porcHora;

    public EmpleadoPlanilla(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad,
                            String codigo, int horasExtras, String fechaIngreso, String area, String cargo,
                            double salario, double porcHora) {
        super(dni, nombre, apellido, fechaNacimiento, direccion, ciudad, codigo, horasExtras, fechaIngreso, area, cargo);
        this.salario = salario;
        this.porcHora = porcHora;
    }

    @Override
    public void imprimir() {
        System.out.println("\nEMPLEADO PLANILLA");
        super.imprimir();
        System.out.println("Salario: " + salario);
        System.out.println("Porc. hora extra: " + porcHora);
    }
}
