import java.util.*;

public class ModeloDatos {
    Map<String, Paciente> pacientes = new HashMap<>();
    Map<String, EmpleadoEventual> eventuales = new HashMap<>();
    Map<String, EmpleadoPlanilla> planillas = new HashMap<>();
    Map<String, Medico> medicos = new HashMap<>();
    List<CitaMedica> citas = new ArrayList<>();

    public void cargarDatosDePrueba() {
        Paciente p1 = new Paciente("1001", "Juan", "Pérez", "1990-05-10", "Calle 1", "Bogotá", "HC1001", "M", "O+", Arrays.asList("Penicilina"));
        Paciente p2 = new Paciente("1002", "María", "Gómez", "1985-11-03", "Calle 2", "Medellín", "HC1002", "F", "A-", Collections.emptyList());
        pacientes.put(p1.dni, p1);
        pacientes.put(p2.dni, p2);

        Medico m1 = new Medico("2001", "Luis", "Ramírez", "1975-02-20", "Av 5", "Cali", "M2001", 0, "2000-01-01", "Consulta", "Médico", 5000, 50, "Cardiología", "101");
        Medico m2 = new Medico("2002", "Ana", "Lopez", "1980-07-15", "Av 7", "Bogotá", "M2002", 0, "2005-03-12", "Consulta", "Médico", 4800, 40, "Pediatría", "102");
        medicos.put(m1.dni, m1);
        medicos.put(m2.dni, m2);
        planillas.put(m1.dni, m1);
        planillas.put(m2.dni, m2);

        EmpleadoEventual ev = new EmpleadoEventual("3001", "Carlos", "Santos", "1992-08-08", "Calle 3", "Cali", "E3001", 10, "2023-06-01", "Admin", "Aux", 20.5, "2024-12-31");
        eventuales.put(ev.dni, ev);

        CitaMedica c1 = new CitaMedica("General", "2025-10-27", "09:00", p1, m1);
        CitaMedica c2 = new CitaMedica("Control", "2025-10-28", "11:00", p2, m2);
        citas.add(c1);
        citas.add(c2);
    }

    public void imprimirTodo() {
        System.out.println("\n--- PACIENTES ---");
        for (Paciente p : pacientes.values()) p.imprimir();
        System.out.println("\n--- MEDICOS ---");
        for (Medico m : medicos.values()) m.imprimir();
        System.out.println("\n--- EMPLEADOS EVENTUALES ---");
        for (EmpleadoEventual e : eventuales.values()) e.imprimir();
        System.out.println("\n--- CITAS ---");
        for (CitaMedica c : citas) c.imprimir();
    }
}
