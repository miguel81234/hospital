public class CitaMedica {
    String servicio, fecha, hora;
    Paciente paciente;
    Medico medico;

    public CitaMedica(String servicio, String fecha, String hora, Paciente paciente, Medico medico) {
        this.servicio = servicio;
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente;
        this.medico = medico;
    }

    public void imprimir() {
        System.out.println("\nCITA MEDICA");
        System.out.println("Servicio: " + servicio);
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
        System.out.println("Paciente: " + paciente.nombre + " " + paciente.apellido);
        System.out.println("Médico: " + medico.nombre + " " + medico.apellido + " (" + medico.especialidad + ")");
        System.out.println("Consultorio: " + medico.consultorio);
    }
}
