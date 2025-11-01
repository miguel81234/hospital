public class EmpleadoEventual extends Empleado {
    double pagoHora;
    String finContrato;

    public EmpleadoEventual(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad,
                            String codigo, int horasExtras, String fechaIngreso, String area, String cargo,
                            double pagoHora, String finContrato) {
        super(dni, nombre, apellido, fechaNacimiento, direccion, ciudad, codigo, horasExtras, fechaIngreso, area, cargo);
        this.pagoHora = pagoHora;
        this.finContrato = finContrato;
    }

    @Override
    public void imprimir() {
        System.out.println("\nEMPLEADO EVENTUAL");
        super.imprimir();
        System.out.println("Pago/hora: " + pagoHora);
        System.out.println("Fin contrato: " + finContrato);
    }
}
