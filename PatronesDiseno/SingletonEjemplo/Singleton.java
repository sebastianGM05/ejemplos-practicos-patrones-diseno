public class Singleton {

    private static Singleton instancia;

    private Singleton() {
        System.out.println("Objeto Singleton creado");
    }

    public static Singleton getInstancia() {

        if (instancia == null) {
            instancia = new Singleton();
        }

        return instancia;
    }

    public void mostrarMensaje() {
        System.out.println("Hola desde Singleton");
    }
} 