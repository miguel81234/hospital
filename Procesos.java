public class Procesos {
    ModeloDatos modelo = new ModeloDatos();

    public void ejecutar() {
        modelo.cargarDatosDePrueba();
        modelo.imprimirTodo();
    }
}
