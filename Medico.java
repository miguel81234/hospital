public class Medico extends EmpleadoPlanilla {
    String especialidad, consultorio;

    public Medico(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad,
                  String codigo, int horasExtras, String fechaIngreso, String area, String cargo,
                  double salario, double porcHora, String especialidad, String consultorio) {
        super(dni, nombre, apellido, fechaNacimiento, direccion, ciudad, codigo, horasExtras, fechaIngreso, area, cargo, salario, porcHora);
        this.especialidad = especialidad;
        this.consultorio = consultorio;
    }

    @Override
    public void imprimir() {
        System.out.println("\nMEDICO");
        super.imprimir();
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Consultorio: " + consultorio);
    }
}
