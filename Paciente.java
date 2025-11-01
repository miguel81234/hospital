import java.util.ArrayList;
import java.util.List;

public class Paciente extends Persona {
    String historia, sexo, sangre;
    List<String> alergias = new ArrayList<>();

    public Paciente(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad,
                    String historia, String sexo, String sangre, List<String> alergias) {
        super(dni, nombre, apellido, fechaNacimiento, direccion, ciudad);
        this.historia = historia;
        this.sexo = sexo;
        this.sangre = sangre;
        if (alergias != null) this.alergias.addAll(alergias);
    }

    @Override
    public void imprimir() {
        System.out.println("\nPACIENTE");
        super.imprimir();
        System.out.println("Historia: " + historia);
        System.out.println("Sexo: " + sexo);
        System.out.println("Sangre: " + sangre);
        System.out.println("Alergias: " + (alergias.isEmpty() ? "Ninguna" : String.join(", ", alergias)));
    }
}
