public class Persona {
    String dni, nombre, apellido, fechaNacimiento, direccion, ciudad;

    public Persona(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.ciudad = ciudad;
    }

    public void imprimir() {
        System.out.println("DNI: " + dni);
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Nacimiento: " + fechaNacimiento);
        System.out.println("Dirección: " + direccion);
        System.out.println("Ciudad: " + ciudad);
    }
}
